package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class FlipProcessor {

    public static BufferedImage horizontalFlip(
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

                result.setRGB(
                        width - 1 - x,
                        y,
                        image.getRGB(x, y));
            }
        }

        return result;
    }

    public static BufferedImage verticalFlip(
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

                result.setRGB(
                        x,
                        height - 1 - y,
                        image.getRGB(x, y));
            }
        }

        return result;
    }
}