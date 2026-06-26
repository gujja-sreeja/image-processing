package com.sreeja.imageprocessing.controller;

import com.sreeja.imageprocessing.service.ImageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:5173")

@RestController
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping("/grayscale")
    public ResponseEntity<byte[]> grayscale(
            @RequestParam("file") MultipartFile file) {

        return imageService.grayscale(file);
    }

    @PostMapping("/brightness")
    public ResponseEntity<byte[]> brightness(
            @RequestParam("file") MultipartFile file,
            @RequestParam("value") int value) {

        return imageService.brightness(file, value);
    }

    @PostMapping("/contrast")
    public ResponseEntity<byte[]> contrast(
            @RequestParam("file") MultipartFile file,
            @RequestParam("factor") double factor) {

        return imageService.contrast(file, factor);
    }

    @PostMapping("/rotate")
    public ResponseEntity<byte[]> rotate(
            @RequestParam("file")
            MultipartFile file,

            @RequestParam("angle")
            double angle) {

        return imageService.rotate(
                file,
                angle);
    }

    @PostMapping("/resize")
    public ResponseEntity<byte[]> resize(
            @RequestParam("file") MultipartFile file,
            @RequestParam("width") int width,
            @RequestParam("height") int height) {

        return imageService.resize(
                file,
                width,
                height);
    }

    @PostMapping("/blur")
    public ResponseEntity<byte[]> blur(
            @RequestParam("file") MultipartFile file) {

        return imageService.blur(file);
    }

    @PostMapping("/sharpen")
    public ResponseEntity<byte[]> sharpen(
            @RequestParam("file") MultipartFile file) {

        return imageService.sharpen(file);
    }

    @PostMapping("/flip-horizontal")
    public ResponseEntity<byte[]> flipHorizontal(
            @RequestParam("file") MultipartFile file) {

        return imageService.horizontalFlip(file);
    }
    @PostMapping("/flip-vertical")
    public ResponseEntity<byte[]> flipVertical(
            @RequestParam("file") MultipartFile file) {

        return imageService.verticalFlip(file);
    }
    @PostMapping("/zoom")
    public ResponseEntity<byte[]> zoom(
            @RequestParam("file") MultipartFile file,
            @RequestParam("factor") double factor) {

        return imageService.zoom(
                file,
                factor);
    }
    @PostMapping("/shape-detection")
    public ResponseEntity<byte[]> shapeDetection(
            @RequestParam("file")
            MultipartFile file) {

        return imageService.shapeDetection(file);
    }
    @PostMapping("/background-removal")
    public ResponseEntity<byte[]> backgroundRemoval(
            @RequestParam("file")
            MultipartFile file) {

        return imageService
                .removeBackground(file);
    }
    @PostMapping("/image-layering")
    public ResponseEntity<byte[]> imageLayering(
            @RequestParam("file1")
            MultipartFile file1,

            @RequestParam("file2")
            MultipartFile file2) {

        return imageService
                .imageLayering(
                        file1,
                        file2);
    }
}