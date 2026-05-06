package com.offroad.dynamiccrafting;

/**
 * Interface mixed into AbstractCraftingScreenHandler to expose dynamic output tracking.
 * Author: offroad_
 */
public interface DynamicCraftingAccessor {
    int dynamicCrafting_getTotalOutput();
    void dynamicCrafting_setTotalOutput(int count);
    String dynamicCrafting_getFormattedTooltip();
}
