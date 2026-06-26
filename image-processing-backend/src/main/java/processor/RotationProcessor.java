package com.sreeja.imageprocessing.processor;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class RotationProcessor {

    public static BufferedImage rotate(
            BufferedImage image,
            double angle) {

        int width =
                image.getWidth();

        int height =
                image.getHeight();

        BufferedImage result =
                new BufferedImage(
                        width,
                        height,
                        image.getType());

        Graphics2D graphics =
                result.createGraphics();

        graphics.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        AffineTransform transform =
                new AffineTransform();

        transform.rotate(
                Math.toRadians(angle),
                width / 2.0,
                height / 2.0);

        graphics.setTransform(
                transform);

        graphics.drawImage(
                image,
                0,
                0,
                null);

        graphics.dispose();

        return result;
    }
}