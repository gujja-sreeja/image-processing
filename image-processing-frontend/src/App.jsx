import "./App.css";
import { useState } from "react";

function App() {

const [selectedFile, setSelectedFile] = useState(null);
const [layerFile, setLayerFile] = useState(null);

const [layerImage, setLayerImage] = useState(null);
const [originalImage, setOriginalImage] = useState(null);
const [processedImage, setProcessedImage] = useState(null);

const [shapeResult,
       setShapeResult] =
       useState("");


const [brightnessValue, setBrightnessValue] = useState(50);
const [contrastValue, setContrastValue] = useState(1.5);
const [rotationAngle, setRotationAngle] =
  useState(90);

const [zoomFactor, setZoomFactor] = useState(2);

const [width, setWidth] = useState(300);
const [height, setHeight] = useState(300);

function handleFileChange(event) {

  const file =
    event.target.files[0];

  setSelectedFile(file);

  if (file) {

    const imageUrl =
      URL.createObjectURL(file);

    setOriginalImage(
      imageUrl
    );

    const img =
      new Image();

    img.onload = () => {

      const shape =
        img.width === img.height
          ? "Square"
          : "Rectangle";

      setShapeResult(
        `Width: ${img.width}px
Height: ${img.height}px
Shape: ${shape}`
      );
    };

    img.src =
      imageUrl;
  }
}

function handleLayerFileChange(event) {

  const file = event.target.files[0];

  setLayerFile(file);

  if (file) {

    setLayerImage(
      URL.createObjectURL(file)
    );
  }
}

async function grayscale() {


if (!selectedFile) {
  alert("Please select a file first");
  return;
}

const formData = new FormData();

formData.append("file", selectedFile);

const response = await fetch(
  "http://localhost:8080/grayscale",
  {
    method: "POST",
    body: formData
  }
);

const blob = await response.blob();

setProcessedImage(
  URL.createObjectURL(blob)
);


}

async function brightness() {


if (!selectedFile) {
  alert("Please select a file first");
  return;
}

const formData = new FormData();

formData.append("file", selectedFile);
formData.append("value", brightnessValue);

const response = await fetch(
  "http://localhost:8080/brightness",
  {
    method: "POST",
    body: formData
  }
);

const blob = await response.blob();

setProcessedImage(
  URL.createObjectURL(blob)
);


}

async function contrast() {


if (!selectedFile) {
  alert("Please select a file first");
  return;
}

const formData = new FormData();

formData.append("file", selectedFile);
formData.append("factor", contrastValue);

const response = await fetch(
  "http://localhost:8080/contrast",
  {
    method: "POST",
    body: formData
  }
);

const blob = await response.blob();

setProcessedImage(
  URL.createObjectURL(blob)
);


}



async function rotate() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData =
    new FormData();

  formData.append(
    "file",
    selectedFile
  );

  formData.append(
    "angle",
    rotationAngle
  );

  const response =
    await fetch(
      "http://localhost:8080/rotate",
      {
        method: "POST",
        body: formData
      }
    );

  const blob =
    await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function resize() {


if (!selectedFile) {
  alert("Please select a file first");
  return;
}

const formData = new FormData();

formData.append("file", selectedFile);
formData.append("width", width);
formData.append("height", height);

const response = await fetch(
  "http://localhost:8080/resize",
  {
    method: "POST",
    body: formData
  }
);

const blob = await response.blob();

setProcessedImage(
  URL.createObjectURL(blob)
);


}

async function blur() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  const response = await fetch(
    "http://localhost:8080/blur",
    {
      method: "POST",
      body: formData
    }
  );

  const blob = await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function sharpen() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  const response = await fetch(
    "http://localhost:8080/sharpen",
    {
      method: "POST",
      body: formData
    }
  );

  const blob = await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function flipHorizontal() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  const response = await fetch(
    "http://localhost:8080/flip-horizontal",
    {
      method: "POST",
      body: formData
    }
  );

  const blob = await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function flipVertical() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  const response = await fetch(
    "http://localhost:8080/flip-vertical",
    {
      method: "POST",
      body: formData
    }
  );

  const blob = await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function zoom() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  formData.append(
    "factor",
    zoomFactor
  );

  const response = await fetch(
    "http://localhost:8080/zoom",
    {
      method: "POST",
      body: formData
    }
  );

  const blob = await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function shapeDetection() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  const response = await fetch(
    "http://localhost:8080/shape-detection",
    {
      method: "POST",
      body: formData
    }
  );

  const blob =
    await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}
async function backgroundRemoval() {

  if (!selectedFile) {
    alert("Please select a file first");
    return;
  }

  const formData = new FormData();

  formData.append(
    "file",
    selectedFile
  );

  const response = await fetch(
    "http://localhost:8080/background-removal",
    {
      method: "POST",
      body: formData
    }
  );

  const blob = await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

async function imageLayering() {

  if (!selectedFile || !layerFile) {

    alert(
      "Please select both images"
    );

    return;
  }

  const formData =
    new FormData();

  formData.append(
    "file1",
    selectedFile
  );

  formData.append(
    "file2",
    layerFile
  );

  const response =
    await fetch(
      "http://localhost:8080/image-layering",
      {
        method: "POST",
        body: formData
      }
    );

  const blob =
    await response.blob();

  setProcessedImage(
    URL.createObjectURL(blob)
  );
}

return ( <div className="container">

  <h1>Image Processing App</h1>

<p>Primary Image</p>

<input
  type="file"
  onChange={handleFileChange}
/>

<br />
<br />

<p>Layer Image</p>

<input
  type="file"
  onChange={handleLayerFileChange}
/>

<br />
<br />

  {selectedFile && (
    <p>
      Selected File: {selectedFile.name}
    </p>
  )}

  {layerFile && (
  <p>
    Layer File: {layerFile.name}
  </p>
)}

 <div className="controls">

  <div>
    <label>
      Brightness: {brightnessValue}
    </label>

    <br />

    <input
      type="range"
      min="-100"
      max="100"
      step="10"
      value={brightnessValue}
      onChange={(e) =>
        setBrightnessValue(
          Number(e.target.value)
        )
      }
    />
  </div>

  <br />

  <div>
    <label>
      Contrast: {contrastValue}
    </label>

    <br />

    <input
      type="range"
      min="0.5"
      max="3"
      step="0.1"
      value={contrastValue}
      onChange={(e) =>
        setContrastValue(
          Number(e.target.value)
        )
      }
    />
  </div>

  <br />

  <div>
    <label>
      Zoom: {zoomFactor}x
    </label>

    <br />

    <input
      type="range"
      min="1"
      max="5"
      step="0.5"
      value={zoomFactor}
      onChange={(e) =>
        setZoomFactor(
          Number(e.target.value)
        )
      }
    />
  </div>

  <br />

  <div>
  <label>
    Rotation: {rotationAngle}°
  </label>

  <br />

  <input
    type="range"
    min="-180"
    max="180"
    step="10"
    value={rotationAngle}
    onChange={(e) =>
      setRotationAngle(
        Number(e.target.value)
      )
    }
  />
</div>

<br />

  <div className="resize-controls">

  <div>
    <label>Width:</label>

    <input
      type="number"
      value={width}
      onChange={(e) =>
        setWidth(
          Number(e.target.value)
        )
      }
    />
  </div>

  <div>
    <label>Height:</label>

    <input
      type="number"
      value={height}
      onChange={(e) =>
        setHeight(
          Number(e.target.value)
        )
      }
    />
  </div>

</div>
</div>

  <button onClick={grayscale}>
    Grayscale
  </button>

  <button onClick={brightness}>
    Brightness
  </button>

  <button onClick={contrast}>
    Contrast
  </button>

  <button onClick={rotate}>
    Rotate
  </button>

  <button onClick={resize}>
    Resize
  </button>

  <button onClick={blur}>
    Blur
  </button>

  <button onClick={sharpen}>
    Sharpen
  </button>

  <button onClick={flipHorizontal}>
    Flip Horizontal
  </button>

  <button onClick={flipVertical}>
    Flip Vertical
  </button>

  <button onClick={zoom}>
    Zoom
  </button>

  <button onClick={shapeDetection}>
    Shape Detection
  </button>

  <button onClick={backgroundRemoval}>
   Background Removal
  </button>

  <button onClick={imageLayering}>
    Image Layering
  </button>

  {shapeResult && (

  <div
    style={{
      marginTop: "20px",
      fontWeight: "bold"
    }}
  >
    <pre>
      {shapeResult}
    </pre>
  </div>

)}

  <div className="image-container">

    <div className="image-card">

      <h2>Original Image</h2>

      {originalImage && (
        <img
          src={originalImage}
          alt="Original"
        />
      )}

    </div>

    <div className="image-card">

  <h2>Layer Image</h2>

  {layerImage && (
    <img
      src={layerImage}
      alt="Layer"
    />
  )}

</div>

    <div className="image-card">

      <h2>Processed Image</h2>

      {processedImage && (
        <>
          <img
            src={processedImage}
            alt="Processed"
          />

          <br />
          <br />

          <a
            href={processedImage}
            download="processed-image.jpg"
          >
            <button className="download-btn">
              Download Image
            </button>
          </a>
        </>
      )}


    </div>

  </div>

</div>


);
}

export default App;
