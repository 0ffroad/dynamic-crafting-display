package com.offroad.dynamiccrafting.mixin;

import com.offroad.dynamiccrafting.CraftingOutputCalculator;
import com.offroad.dynamiccrafting.DynamicCraftingAccessor;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.AbstractCraftingScreenHandler;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.screen.ScreenHandler;

import java.util.List;
import net.minecraft.util.Formatting;

/**
 * Injects into HandledScreen to add the total output tooltip line when
 * hovering over the crafting result slot.
 * Author: offroad_
 */
@Mixin(value = HandledScreen.class, priority = 900)
public abstract class CraftingTooltipMixin {

    @Shadow
    protected ScreenHandler handler;

    @Shadow
    protected Slot focusedSlot;

    /**
     * After vanilla draws the tooltip for the focused slot, if it's the result slot
     * in a crafting screen, we inject an extra line.
     */
    @Inject(
        method = "drawMouseoverTooltip",
        at = @At("HEAD")
    )
    private void onDrawTooltipHead(DrawContext context, int x, int y, CallbackInfo ci) {
        // Mark the slot before tooltip draw so our tooltip injection can fire
    }

    /**
     * We use a separate event approach: inject into the getTooltipFromItem equivalent.
     * Since Fabric API provides ItemTooltipCallback, we register that in the main mod init.
     * This mixin just ensures the screen is flagged correctly.
     */
    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V"
        )
    )
    private void beforeTooltipDraw(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (focusedSlot instanceof CraftingResultSlot && handler instanceof AbstractCraftingScreenHandler) {
            DynamicCraftingAccessor accessor = (DynamicCraftingAccessor) handler;
            int total = accessor.dynamicCrafting_getTotalOutput();
            // Store for pickup by the tooltip event handler
            DynamicTooltipState.hoveredTotal = total;
            DynamicTooltipState.isHoveringResult = total > 0;
        } else {
            DynamicTooltipState.isHoveringResult = false;
            DynamicTooltipState.hoveredTotal = 0;
        }
    }
}
