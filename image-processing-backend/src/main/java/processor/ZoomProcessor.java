package com.sreeja.imageprocessing.processor;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class ZoomProcessor {

    public static BufferedImage zoom(
            BufferedImage image,
            double factor) {

        int newWidth =
                (int)(image.getWidth() * factor);

        int newHeight =
                (int)(image.getHeight() * factor);

        BufferedImage zoomedImage =
                new BufferedImage(
                        newWidth,
                        newHeight,
                        BufferedImage.TYPE_INT_RGB);

        Graphics2D graphics =
                zoomedImage.createGraphics();

        graphics.drawImage(
                image,
                0,
                0,
                newWidth,
                newHeight,
                null);

        graphics.dispose();

        return zoomedImage;
    }
}
