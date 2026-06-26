# Image Processing Application

## Overview

The **Image Processing Application** is a full-stack web application developed using **Spring Boot** and **React**. It enables users to upload images and apply various image processing operations through an interactive web interface. The processed image is displayed instantly and can be downloaded.

This project was developed as part of an internship to demonstrate image processing techniques, RESTful API development, and frontend-backend integration.

---

## Features

The application provides the following image processing operations:

* Grayscale Conversion
* Brightness Adjustment
* Contrast Enhancement
* Image Rotation (Custom Angle)
* Image Resizing
* Blur Effect
* Image Sharpening
* Horizontal Flip
* Vertical Flip
* Image Zoom
* Shape Detection (Displays Width, Height, and Shape Classification)
* Background Removal (Color-based)
* Image Layering

---

## Technologies Used

### Backend

* Java 17
* Spring Boot
* Maven
* Java AWT
* BufferedImage
* ImageIO

### Frontend

* React.js
* Vite
* JavaScript
* HTML5
* CSS3

---

## Project Structure

```
Image-Processing-Application
│
├── image-processing-backend
│   ├── src
│   ├── pom.xml
│   └── ...
│
└── image-processing-frontend
    ├── src
    ├── public
    ├── package.json
    └── ...
```

---

## Installation

### Clone Repository

```bash
git clone https://github.com/sreeja-gujja/Image-processing-application.git
```

---

### Backend Setup

Navigate to the backend folder:

```bash
cd image-processing-backend
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend starts on:

```
http://localhost:8080
```

---

### Frontend Setup

Navigate to the frontend folder:

```bash
cd image-processing-frontend
```

Install dependencies:

```bash
npm install
```

Run the application:

```bash
npm run dev
```

Open:

```
http://localhost:5173
```

---

## Application Workflow

1. Upload an image.
2. Select an image processing operation.
3. Backend processes the image.
4. Processed image is displayed.
5. Download the processed image if required.

---

