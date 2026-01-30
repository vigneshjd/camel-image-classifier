# Quick Start Guide

## Getting Started in 3 Steps

### 1. Build the Project
```batch
gradlew.bat build
```

### 2. Run the Application
```batch
gradlew.bat run
```
OR use the convenience script:
```batch
build-and-run.bat
```

### 3. Test with Images
- Place any JPEG image in `data/input/` folder
- Watch the console for classification results
- Check `data/output/` for detailed text results
- Check `data/classified/` for processed images

## First Run

On the first run, the application will download a pre-trained ResNet model from the DJL model zoo (~100MB). This is a one-time download.

## Example Workflow

1. **Start the app:**
   ```batch
   run.bat
   ```

2. **Add an image:**
   - Copy a JPEG file (e.g., `dog.jpg`) to `data/input/`

3. **View results:**
   - Console will show: "Top prediction: golden retriever (95.23%)"
   - File `data/output/20260104-123456-dog.txt` will contain detailed results
   - Image moved to `data/classified/20260104-123456-dog.jpg`

## Supported Image Formats

- `.jpg`
- `.jpeg`
- `.JPG`
- `.JPEG`

## Stopping the Application

Press `Ctrl+C` in the console to stop the application gracefully.

## Troubleshooting

### Build Fails
- Ensure Java 21 is installed: `java -version`
- Delete `.gradle` folder and rebuild

### No Classification Results
- Check that images are JPEG format
- Verify images are in `data/input/` folder
- Check console for error messages

### Model Download Issues
- Ensure internet connection is active
- The model will be cached after first download
- Check `~/.djl.ai/` folder for cached models

## What's Next?

- Try different types of images (animals, objects, vehicles)
- Monitor the `data/output/` folder for classification results
- Check the confidence scores for different predictions

## Technical Details

- **Framework**: Apache Camel 4.4.0
- **ML Library**: Deep Java Library (DJL) 0.28.0
- **Model**: ResNet (PyTorch) trained on ImageNet
- **Categories**: 1000+ image classes from ImageNet dataset
