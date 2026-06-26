package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class ShapeDetectionProcessor {

    public static BufferedImage detectShapes(
            BufferedImage image) {

        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage result =
                new BufferedImage(
                        width,
                        height,
                        BufferedImage.TYPE_INT_RGB);

        for (int y = 1; y < height - 1; y++) {

            for (int x = 1; x < width - 1; x++) {

                int rgb1 =
                        image.getRGB(x, y);

                int rgb2 =
                        image.getRGB(x + 1, y);

                int diff =
                        Math.abs(rgb1 - rgb2);

                if (diff > 1000000) {

                    result.setRGB(
                            x,
                            y,
                            0x000000);
                } else {

                    result.setRGB(
                            x,
                            y,
                            0xFFFFFF);
                }
            }
        }

        return result;
    }
    public static String classifyShape(
            BufferedImage image) {

        int width =
                image.getWidth();

        int height =
                image.getHeight();

        if (width == height) {

            return "Square";
        }

        return "Rectangle";
    }
}
