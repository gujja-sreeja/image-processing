package com.sreeja.imageprocessing.processor;

import java.awt.image.BufferedImage;

public class BlurProcessor {

    public static BufferedImage blur(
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

                int red = 0;
                int green = 0;
                int blue = 0;

                for (int ky = -1; ky <= 1; ky++) {

                    for (int kx = -1; kx <= 1; kx++) {

                        int rgb =
                                image.getRGB(
                                        x + kx,
                                        y + ky);

                        red +=
                                (rgb >> 16) & 0xff;

                        green +=
                                (rgb >> 8) & 0xff;

                        blue +=
                                rgb & 0xff;
                    }
                }

                red /= 9;
                green /= 9;
                blue /= 9;

                int blurredRgb =
                        (red << 16)
                                | (green << 8)
                                | blue;

                result.setRGB(
                        x,
                        y,
                        blurredRgb);
            }
        }

        return result;
    }
}
