/* JNativeHook: Global keyboard and mouse listeners for Java.
 * Copyright (C) 2006-2020 Alexander Barker.  All Rights Received.
 * https://github.com/kwhat/jnativehook/
 *
 * JNativeHook is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published
 * by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * JNativeHook is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.github.kwhat.jnativehook;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

/** Captures screenshots through the native library. */
public final class ScreenCapture {
    private ScreenCapture() {
    }

    /**
     * Captures a region of the default X11 screen. The coordinates are in native
     * pixels relative to the screen's upper left corner. The region must fit
     * entirely within that screen. Capture does not require a registered hook.
     *
     * @param region the region to capture
     * @return the captured image
     * @throws NullPointerException if the region is null
     * @throws IllegalArgumentException if the region exceeds the coordinate or image size limits
     * @throws AWTException if the region could not be captured
     * @throws UnsupportedOperationException if the native library was built without X11 capture
     * @since 3.0
     */
    public static BufferedImage capture(Rectangle region) throws AWTException {
        int x = region.x;
        int y = region.y;
        int width = region.width;
        int height = region.height;
        if (x < 0 || x > Short.MAX_VALUE || y < 0 || y > Short.MAX_VALUE ||
                width <= 0 || width > 0xffff || height <= 0 || height > 0xffff ||
                (long) width * height > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Capture region is outside the supported range: " + region);
        }

        int[] pixels = GlobalScreen.capturePixels(x, y, width, height);
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        image.setRGB(0, 0, width, height, pixels, 0, width);
        return image;
    }
}
