package com.cpsx.util;

import net.minecraft.client.gui.Gui;

public final class RenderUtil {
    public static final int BACKGROUND = 0xEE0B0B0D;
    public static final int BUTTON = 0xFF18181C;
    public static final int RED = 0xFFE0242F;
    public static final int WHITE = 0xFFF2F2F2;
    public static final int GREY = 0xFF9A9AA2;

    private RenderUtil() {}

    /** Rectangle with clipped corners, which reads as rounded at GUI sizes. */
    public static void rounded(int x, int y, int w, int h, int color) {
        Gui.drawRect(x + 2, y, x + w - 2, y + 1, color);
        Gui.drawRect(x + 1, y + 1, x + w - 1, y + 2, color);
        Gui.drawRect(x, y + 2, x + w, y + h - 2, color);
        Gui.drawRect(x + 1, y + h - 2, x + w - 1, y + h - 1, color);
        Gui.drawRect(x + 2, y + h - 1, x + w - 2, y + h, color);
    }

    public static int blend(int from, int to, float t) {
        int result = 0;
        for (int shift = 0; shift <= 24; shift += 8) {
            int a = (from >>> shift) & 255;
            int b = (to >>> shift) & 255;
            result |= (int) (a + (b - a) * t) << shift;
        }
        return result;
    }
}
