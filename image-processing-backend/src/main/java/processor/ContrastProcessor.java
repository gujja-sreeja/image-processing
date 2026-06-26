package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class ContrastProcessor {

    public static BufferedImage increaseContrast(
            BufferedImage image,
            double factor) {

        int width = image.getWidth();
        int height = image.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int rgb = image.getRGB(x, y);

                int red = (rgb >> 16) & 0xff;
                int green = (rgb >> 8) & 0xff;
                int blue = rgb & 0xff;

                red = (int)((red - 128) * factor + 128);
                green = (int)((green - 128) * factor + 128);
                blue = (int)((blue - 128) * factor + 128);

                red = Math.max(0, Math.min(255, red));
                green = Math.max(0, Math.min(255, green));
                blue = Math.max(0, Math.min(255, blue));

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

