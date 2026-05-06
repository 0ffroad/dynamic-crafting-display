package com.offroad.dynamiccrafting.mixin;

import com.offroad.dynamiccrafting.CraftingOutputCalculator;
import com.offroad.dynamiccrafting.DynamicCountTracker;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Intercepts DrawContext.drawItemInSlot to replace the count label string
 * with our calculated total when rendering the crafting result slot.
 * Author: offroad_
 */
@Mixin(DrawContext.class)
public class DrawContextMixin {

    /**
     * Modify the count string drawn in the slot overlay.
     * When DynamicCountTracker.isResultSlot is true, we replace the vanilla
     * count string with our computed total.
     */
    @ModifyArg(
        method = "drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Ljava/lang/String;IIIZ)I"
        ),
        index = 1
    )
    private String modifyCountText(String original) {
        if (DynamicCountTracker.isResultSlot && DynamicCountTracker.pendingCount > 0) {
            return CraftingOutputCalculator.formatShortCount(DynamicCountTracker.pendingCount);
        }
        return original;
    }
}
