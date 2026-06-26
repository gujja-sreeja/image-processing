package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class BackgroundRemovalProcessor {

    public static BufferedImage removeBackground(
            BufferedImage image) {

        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage result =
                new BufferedImage(
                        width,
                        height,
                        BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int rgb = image.getRGB(x, y);

                int red =
                        (rgb >> 16) & 0xff;

                int green =
                        (rgb >> 8) & 0xff;

                int blue =
                        rgb & 0xff;

                /*
                 * Aggressive green removal
                 */
                if (green > 30 &&
                        green > red  &&
                        green > blue ) {

                    result.setRGB(
                            x,
                            y,
                            0xFFFFFF);
                }
                else {

                    result.setRGB(
                            x,
                            y,
                            rgb);
                }
            }
        }

        return result;
    }
}