package com.offroad.dynamiccrafting.mixin;

import com.offroad.dynamiccrafting.CraftingOutputCalculator;
import com.offroad.dynamiccrafting.DynamicCraftingMod;
import net.minecraft.client.gui.screen.ingame.CraftingScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

/**
 * Mixin for the Crafting Table (3x3) screen.
 * Hooks into tooltip rendering for the result slot to inject total output info.
 * Author: offroad_
 */
@Mixin(CraftingScreen.class)
public abstract class CraftingScreenMixin extends HandledScreen<CraftingScreenHandler> {

    public CraftingScreenMixin(CraftingScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
    }

    /**
     * Injects into the slot rendering to tag the output slot with dynamic count data.
     * The actual tooltip modification is handled in ItemRendererMixin.
     */
    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo ci) {
        DynamicCraftingMod.LOGGER.debug("[DCD] CraftingScreen initialized");
    }
}
