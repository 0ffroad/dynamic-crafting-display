package com.offroad.dynamiccrafting.mixin;

import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin for the player Inventory screen (2x2 crafting grid).
 * The core logic is shared via HandledScreen mixins above —
 * this exists to ensure the inventory screen is also covered
 * and to add any inventory-specific hooks if needed.
 * Author: offroad_
 */
@Mixin(InventoryScreen.class)
public class InventoryCraftingScreenMixin {

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo ci) {
        // Inventory screen shares AbstractCraftingScreenHandler logic
        // Coverage is handled by the HandledScreen-level mixins
    }
}
