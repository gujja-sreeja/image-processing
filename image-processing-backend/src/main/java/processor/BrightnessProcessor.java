package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class BrightnessProcessor {

    public static BufferedImage increaseBrightness(
            BufferedImage image,
            int brightness) {

        int width = image.getWidth();
        int height = image.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int rgb = image.getRGB(x, y);

                int red = (rgb >> 16) & 0xff;
                int green = (rgb >> 8) & 0xff;
                int blue = rgb & 0xff;

                red += brightness;
                green += brightness;
                blue += brightness;

                red = Math.min(255, red);
                green = Math.min(255, green);
                blue = Math.min(255, blue);

                int newRgb =
                        (red << 16) |
                                (green << 8) |
                                blue;

                image.setRGB(x, y, newRgb);
            }
        }

        return image;
    }
}
