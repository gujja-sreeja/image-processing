package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class GrayscaleProcessor {

    public static BufferedImage convertToGrayscale(
            BufferedImage image) {

        int width = image.getWidth();
        int height = image.getHeight();

        for (int y = 0; y < height; y++) {

            for (int x = 0; x < width; x++) {

                int rgb = image.getRGB(x, y);

                int red = (rgb >> 16) & 0xff;
                int green = (rgb >> 8) & 0xff;
                int blue = rgb & 0xff;

                int gray =
                        (red + green + blue) / 3;

                int grayRgb =
                        (gray << 16) |
                                (gray << 8) |
                                gray;

                image.setRGB(x, y, grayRgb);
            }
        }

        return image;
    }
}

