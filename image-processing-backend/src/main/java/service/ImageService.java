package com.sreeja.imageprocessing.service;

import java.io.ByteArrayOutputStream;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import com.sreeja.imageprocessing.processor.ResizeProcessor;
import com.sreeja.imageprocessing.processor.BlurProcessor;
import com.sreeja.imageprocessing.processor.SharpProcessor;
import com.sreeja.imageprocessing.processor.FlipProcessor;
import com.sreeja.imageprocessing.processor.ZoomProcessor;
import com.sreeja.imageprocessing.processor.ShapeDetectionProcessor;
import com.sreeja.imageprocessing.processor.BackgroundRemovalProcessor;
import com.sreeja.imageprocessing.processor.ImageLayeringProcessor;

import com.sreeja.imageprocessing.processor.BrightnessProcessor;
import com.sreeja.imageprocessing.processor.ContrastProcessor;
import com.sreeja.imageprocessing.processor.GrayscaleProcessor;
import com.sreeja.imageprocessing.processor.RotationProcessor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

@Service
public class ImageService {

    public String getStatus() {
        return "Image Processing Backend is Running!";
    }

    public ResponseEntity<byte[]> grayscale(MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage grayImage =
                    GrayscaleProcessor.convertToGrayscale(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    grayImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=grayscale.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> brightness(
            MultipartFile file,
            int value) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage brightImage =
                    BrightnessProcessor.increaseBrightness(
                            image,
                            value);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    brightImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=brightness.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> contrast(
            MultipartFile file,
            double factor) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage contrastImage =
                    ContrastProcessor.increaseContrast(
                            image,
                            factor);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    contrastImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=contrast.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> rotate(
            MultipartFile file,
            double angle) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage rotatedImage =
                    RotationProcessor.rotate(
                            image,
                            angle);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    rotatedImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=rotation.jpg")
                    .contentType(
                            MediaType.IMAGE_JPEG)
                    .body(
                            outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .badRequest()
                    .build();
        }
    }
    public ResponseEntity<byte[]> resize(
            MultipartFile file,
            int width,
            int height) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage resizedImage =
                    ResizeProcessor.resize(
                            image,
                            width,
                            height);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    resizedImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=resized.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> blur(
            MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage blurredImage =
                    BlurProcessor.blur(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    blurredImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=blur.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> sharpen(
            MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage sharpenedImage =
                    SharpProcessor.sharpen(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    sharpenedImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=sharpen.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> horizontalFlip(
            MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage flippedImage =
                    FlipProcessor.horizontalFlip(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    flippedImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=horizontal-flip.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }
    public ResponseEntity<byte[]> verticalFlip(
            MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage flippedImage =
                    FlipProcessor.verticalFlip(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    flippedImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=vertical-flip.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    public ResponseEntity<byte[]> zoom(
            MultipartFile file,
            double factor) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage zoomedImage =
                    ZoomProcessor.zoom(
                            image,
                            factor);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    zoomedImage,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=zoom.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }
    public ResponseEntity<byte[]> shapeDetection(
            MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage result =
                    ShapeDetectionProcessor
                            .detectShapes(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    result,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=shape-detection.jpg")
                    .contentType(
                            MediaType.IMAGE_JPEG)
                    .body(
                            outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .badRequest()
                    .build();
        }
    }
    public ResponseEntity<byte[]> removeBackground(
            MultipartFile file) {

        try {

            BufferedImage image =
                    readImage(file);

            BufferedImage result =
                    BackgroundRemovalProcessor
                            .removeBackground(image);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    result,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=background-removed.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }
    public ResponseEntity<byte[]> imageLayering(
            MultipartFile file1,
            MultipartFile file2) {

        try {

            BufferedImage image1 =
                    readImage(file1);

            BufferedImage image2 =
                    readImage(file2);

            BufferedImage result =
                    ImageLayeringProcessor
                            .layerImages(
                                    image1,
                                    image2);

            ByteArrayOutputStream outputStream =
                    new ByteArrayOutputStream();

            ImageIO.write(
                    result,
                    "jpg",
                    outputStream);

            return ResponseEntity.ok()
                    .contentType(
                            MediaType.IMAGE_JPEG)
                    .body(
                            outputStream.toByteArray());

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest()
                    .build();
        }
    }
    private BufferedImage readImage(
            MultipartFile file) throws Exception {

        return ImageIO.read(
                file.getInputStream());
    }

    private void saveImage(
            BufferedImage image,
            String fileName) throws Exception {

        ImageIO.write(
                image,
                "jpg",
                new File(fileName));
    }
}