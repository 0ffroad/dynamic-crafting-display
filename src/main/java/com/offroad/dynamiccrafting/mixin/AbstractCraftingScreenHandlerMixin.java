package com.offroad.dynamiccrafting.mixin;

import com.offroad.dynamiccrafting.CraftingOutputCalculator;
import com.offroad.dynamiccrafting.DynamicCraftingAccessor;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.AbstractCraftingScreenHandler;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

/**
 * Mixin targeting AbstractCraftingScreenHandler to intercept recipe updates.
 * This covers both the 3x3 crafting table and the 2x2 player inventory grid.
 * Author: offroad_
 */
@Mixin(AbstractCraftingScreenHandler.class)
public class AbstractCraftingScreenHandlerMixin implements DynamicCraftingAccessor {

    // Stores the most recently calculated total output for this handler
    private int dynamicCrafting_totalOutput = 0;
    private String dynamicCrafting_formattedTooltip = "";

    @Inject(
        method = "updateResult",
        at = @At("TAIL")
    )
    private static void onUpdateResult(
            int syncId,
            World world,
            net.minecraft.entity.player.PlayerEntity player,
            RecipeInputInventory craftingInventory,
            net.minecraft.screen.slot.CraftingResultSlot resultSlot,
            CallbackInfo ci
    ) {
        // Static injection — actual handler instance tracking is done via the accessor interface
    }

    @Override
    public int dynamicCrafting_getTotalOutput() {
        return dynamicCrafting_totalOutput;
    }

    @Override
    public void dynamicCrafting_setTotalOutput(int count) {
        this.dynamicCrafting_totalOutput = count;
        this.dynamicCrafting_formattedTooltip = CraftingOutputCalculator.formatCount(count);
    }

    @Override
    public String dynamicCrafting_getFormattedTooltip() {
        return dynamicCrafting_formattedTooltip;
    }
}
