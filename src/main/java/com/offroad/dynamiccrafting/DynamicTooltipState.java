package com.offroad.dynamiccrafting;

/**
 * Shared state used to communicate between the screen mixin and the tooltip event handler.
 * Single-threaded client-side use only.
 * Author: offroad_
 */
public class DynamicTooltipState {

    /** Whether the player is currently hovering over a crafting result slot. */
    public static boolean isHoveringResult = false;

    /** The total calculated output for the current hover. */
    public static int hoveredTotal = 0;
}
