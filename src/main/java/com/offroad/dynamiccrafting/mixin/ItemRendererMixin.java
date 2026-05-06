package com.offroad.dynamiccrafting.mixin;

import com.offroad.dynamiccrafting.CraftingOutputCalculator;
import com.offroad.dynamiccrafting.DynamicCraftingAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.AbstractCraftingScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Main rendering mixin — overrides count label and tooltip for the crafting result slot.
 * Author: offroad_
 */
@Mixin(HandledScreen.class)
public abstract class ItemRendererMixin {

    @Shadow
    protected ScreenHandler handler;

    @Shadow
    protected abstract void drawMouseoverTooltip(DrawContext context, int x, int y);

    /**
     * Intercepts item count rendering in slots.
     * When the slot is a CraftingResultSlot and the handler supports dynamic output,
     * we replace the drawn count with the calculated total.
     */
    @Inject(
        method = "drawSlot",
        at = @At("HEAD")
    )
    private void onDrawSlotPre(DrawContext context, Slot slot, CallbackInfo ci) {
        // We tag the result slot's stack with a custom count before it's rendered
        if (slot instanceof CraftingResultSlot && handler instanceof AbstractCraftingScreenHandler) {
            DynamicCraftingAccessor accessor = (DynamicCraftingAccessor) handler;
            int total = accessor.dynamicCrafting_getTotalOutput();
            if (total > 1) {
                // Store the real count to restore after rendering
                DynamicCountTracker.pendingCount = total;
                DynamicCountTracker.isResultSlot = true;
            }
        }
    }

    @Inject(
        method = "drawSlot",
        at = @At("TAIL")
    )
    private void onDrawSlotPost(DrawContext context, Slot slot, CallbackInfo ci) {
        if (slot instanceof CraftingResultSlot) {
            DynamicCountTracker.isResultSlot = false;
            DynamicCountTracker.pendingCount = -1;
        }
    }

    /**
     * Injects additional tooltip lines when hovering over the crafting result slot.
     */
    @Inject(
        method = "render",
        at = @At("TAIL")
    )
    private void onRender(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        // Tooltip injection is handled via the drawMouseoverTooltip path
        // We pre-calculate output during screen handler updates
        if (handler instanceof AbstractCraftingScreenHandler craftingHandler) {
            recalculateDynamicOutput(craftingHandler);
        }
    }

    private void recalculateDynamicOutput(AbstractCraftingScreenHandler craftingHandler) {
        // Get the crafting inventory from the handler
        var inventory = craftingHandler.getCraftingInput();
        if (inventory == null) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return;

        // Find the current recipe
        var recipeManager = client.world.getRecipeManager();
        var optional = recipeManager.getFirstMatch(
            net.minecraft.recipe.RecipeType.CRAFTING,
            inventory,
            client.world
        );

        DynamicCraftingAccessor accessor = (DynamicCraftingAccessor) craftingHandler;

        if (optional.isPresent()) {
            int total = CraftingOutputCalculator.calculateTotalOutput(inventory, optional.get());
            accessor.dynamicCrafting_setTotalOutput(total);
        } else {
            accessor.dynamicCrafting_setTotalOutput(0);
        }
    }
}
