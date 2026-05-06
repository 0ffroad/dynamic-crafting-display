package com.offroad.dynamiccrafting;

/**
 * Simple static state holder used to pass the dynamic count from the slot
 * pre-draw hook into the item count renderer.
 *
 * This is safe because Minecraft's rendering is single-threaded on the client.
 * Author: offroad_
 */
public class DynamicCountTracker {

    /** The total calculated output to display, or -1 if not applicable. */
    public static int pendingCount = -1;

    /** Whether we are currently rendering the crafting result slot. */
    public static boolean isResultSlot = false;

    public static void reset() {
        pendingCount = -1;
        isResultSlot = false;
    }
}
