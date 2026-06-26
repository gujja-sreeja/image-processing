package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class SharpProcessor {

    public static BufferedImage sharpen(
            BufferedImage image) {

        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage result =
                new BufferedImage(
                        width,
                        height,
                        BufferedImage.TYPE_INT_RGB);

        int[][] kernel = {
                {0, -1, 0},
                {-1, 5, -1},
                {0, -1, 0}
        };

        for (int y = 1; y < height - 1; y++) {

            for (int x = 1; x < width - 1; x++) {

                int red = 0;
                int green = 0;
                int blue = 0;

                for (int ky = -1; ky <= 1; ky++) {

                    for (int kx = -1; kx <= 1; kx++) {

                        int rgb =
                                image.getRGB(
                                        x + kx,
                                        y + ky);

                        int factor =
                                kernel[ky + 1][kx + 1];

                        red +=
                                ((rgb >> 16) & 0xff)
                                        * factor;

                        green +=
                                ((rgb >> 8) & 0xff)
                                        * factor;

                        blue +=
                                (rgb & 0xff)
                                        * factor;
                    }
                }

                red = Math.min(
                        255,
                        Math.max(0, red));

                green = Math.min(
                        255,
                        Math.max(0, green));

                blue = Math.min(
                        255,
                        Math.max(0, blue));

                int sharpenedRgb =
                        (red << 16)
                                | (green << 8)
                                | blue;

                result.setRGB(
                        x,
                        y,
                        sharpenedRgb);
            }
        }

        return result;
    }
}

