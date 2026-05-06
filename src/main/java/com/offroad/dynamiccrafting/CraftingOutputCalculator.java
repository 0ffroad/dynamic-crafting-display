package com.offroad.dynamiccrafting;

import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;

/**
 * Utility class for calculating total crafting output based on all input items.
 * Author: offroad_
 */
public class CraftingOutputCalculator {

    /**
     * Calculates the total number of items that would be crafted given the current
     * crafting grid contents and the matched recipe.
     *
     * @param inventory  The crafting grid inventory
     * @param recipe     The currently matched crafting recipe
     * @return Total item count across all possible crafting batches
     */
    public static int calculateTotalOutput(RecipeInputInventory inventory, RecipeEntry<CraftingRecipe> recipe) {
        if (recipe == null || inventory == null) return 0;

        ItemStack baseOutput = recipe.value().getResult(null);
        if (baseOutput.isEmpty()) return 0;

        int baseOutputCount = baseOutput.getCount();
        int maxBatches = getMaxCraftingBatches(inventory, recipe.value());

        return baseOutputCount * maxBatches;
    }

    /**
     * Determines the maximum number of times a recipe can be crafted given
     * the current inventory contents.
     */
    private static int getMaxCraftingBatches(RecipeInputInventory inventory, CraftingRecipe recipe) {
        // Build a copy of slot counts to simulate consumption
        int size = inventory.size();
        int[] slotCounts = new int[size];

        for (int i = 0; i < size; i++) {
            ItemStack stack = inventory.getStack(i);
            slotCounts[i] = stack.isEmpty() ? 0 : stack.getCount();
        }

        // Find the minimum batches possible across all ingredient slots
        // We determine this by finding the slot with the fewest items
        // relative to the recipe's ingredient requirements.
        int minBatches = Integer.MAX_VALUE;
        boolean hasAnyIngredient = false;

        for (int i = 0; i < size; i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isEmpty()) {
                hasAnyIngredient = true;
                // Each slot contributes floor(count / 1) batches since recipes consume 1 per slot
                // (most recipes consume exactly 1 item per occupied slot per craft)
                int batchesFromSlot = stack.getCount(); // 1 item consumed per craft per slot
                if (batchesFromSlot < minBatches) {
                    minBatches = batchesFromSlot;
                }
            }
        }

        return hasAnyIngredient ? minBatches : 0;
    }

    /**
     * Formats a raw item count into a human-readable stacks + remainder string.
     * e.g. 68 -> "1 stack + 4", 64 -> "1 stack", 32 -> "32"
     *
     * @param count The total item count
     * @return Formatted string
     */
    public static String formatCount(int count) {
        if (count <= 0) return "0";
        int stacks = count / 64;
        int remainder = count % 64;

        if (stacks == 0) {
            return String.valueOf(remainder);
        } else if (remainder == 0) {
            return stacks + (stacks == 1 ? " stack" : " stacks");
        } else {
            return stacks + (stacks == 1 ? " stack" : " stacks") + " + " + remainder;
        }
    }

    /**
     * Formats a short display label for the output slot count overlay.
     * Keeps it compact: 64 → "64", 128 → "128", 320 → "320"
     */
    public static String formatShortCount(int count) {
        if (count <= 0) return "";
        if (count == 1) return ""; // vanilla hides "1"
        return String.valueOf(count);
    }
}
