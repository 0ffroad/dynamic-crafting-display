package com.offroad.dynamiccrafting;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public class DynamicCraftingMod implements ClientModInitializer {

    public static final String MOD_ID = "dynamic-crafting-display";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("[Dynamic Crafting Display] Initialized — by offroad_");
        registerTooltipHandler();
    }

    private void registerTooltipHandler() {
        ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipType, lines) -> {
            if (!DynamicTooltipState.isHoveringResult) return;

            int total = DynamicTooltipState.hoveredTotal;
            if (total <= 0) return;

            String formatted = CraftingOutputCalculator.formatCount(total);
            String label = "Total: " + formatted;

            // Insert after the item name (index 1), using vanilla gray styling
            Text tooltipLine = Text.literal(label).formatted(Formatting.GRAY);

            if (lines.size() >= 1) {
                lines.add(1, tooltipLine);
            } else {
                lines.add(tooltipLine);
            }
        });
    }
}
