package com.sreeja.imageprocessing.processor;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class ResizeProcessor {

    public static BufferedImage resize(
            BufferedImage image,
            int width,
            int height) {

        BufferedImage resized =
                new BufferedImage(
                        width,
                        height,
                        image.getType());

        Graphics2D graphics =
                resized.createGraphics();

        graphics.drawImage(
                image,
                0,
                0,
                width,
                height,
                null);

        graphics.dispose();

        return resized;
    }
}
