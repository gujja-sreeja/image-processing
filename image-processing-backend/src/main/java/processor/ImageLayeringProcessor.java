package com.sreeja.imageprocessing.processor;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class ImageLayeringProcessor {

    public static BufferedImage layerImages(
            BufferedImage image1,
            BufferedImage image2) {

        int width =
                Math.min(
                        image1.getWidth(),
                        image2.getWidth());

        int height =
                Math.min(
                        image1.getHeight(),
                        image2.getHeight());

        BufferedImage result =
                new BufferedImage(
                        width,
                        height,
                        BufferedImage.TYPE_INT_RGB);

        Graphics2D graphics =
                result.createGraphics();

        graphics.drawImage(
                image1,
                0,
                0,
                width,
                height,
                null);

        graphics.setComposite(
                java.awt.AlphaComposite.getInstance(
                        java.awt.AlphaComposite.SRC_OVER,
                        0.5f));

        graphics.drawImage(
                image2,
                0,
                0,
                width,
                height,
                null);

        graphics.dispose();

        return result;
    }
}
