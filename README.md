# Image Classification with Apache Camel and DJL

This project demonstrates image classification using Apache Camel for workflow orchestration and Deep Java Library (DJL) for machine learning inference.

## Features

- **Automatic Image Processing**: Watches a folder for JPEG images
- **Deep Learning Classification**: Uses pre-trained ResNet model from MXNet via Camel DJL component
- **Results Output**: Saves classification results to text files
- **File Organization**: Automatically moves processed images to a classified folder

## Prerequisites

- Java 21 (specifically 21.0.9)
- Gradle (wrapper included)

## Project Structure

```
camel-image-classifier/
├── src/main/java/com/example/imageclassifier/
│   ├── MainApp.java                          # Main application entry point
│   ├── processor/
│   │   ├── ClassificationsFormatter.java     # Formats DJL Classifications output
│   │   ├── MapResultsFormatter.java          # Formats Map-based results
│   │   └── FallbackFormatter.java            # Formats unexpected result types
│   └── routes/
│       └── ImageClassificationRoutes.java    # Camel routes for file processing
├── data/
│   ├── input/                                # Place JPEG images here
│   ├── output/                               # Classification results (text files)
│   └── classified/                           # Processed images moved here
├── build.gradle                              # Gradle build configuration
└── settings.gradle                           # Gradle settings
```

## How to Run

### Option 1: Using the batch file (Windows)
```batch
build-and-run.bat
```

### Option 2: Using Gradle directly
```batch
gradlew.bat build
gradlew.bat run
```

### Option 3: Run without build
```batch
run.bat
```

## Usage

1. **Start the application** using one of the methods above
2. **Place JPEG images** in the `data/input` folder
3. **Check the output**:
   - Classification results: `data/output/*.txt`
   - Processed images: `data/classified/`
4. **Stop the application** by pressing `Ctrl+C`

## How It Works

1. **File Monitoring**: Apache Camel monitors the `data/input` folder for JPEG files
2. **Image Classification**: When a JPEG is detected, the Camel DJL component processes the image using a pre-trained ResNet model from MXNet
3. **Results Formatting**: Results are formatted by specialized processor beans based on the output type
4. **Results Generation**: The top 5 predictions with confidence scores are saved to text files
5. **File Management**: The processed image is moved to `data/classified/` with a timestamp

## Example Output

```
Image: cat.jpg
Top Prediction: tabby cat (Confidence: 87.34%)

Top 5 predictions:
1. tabby cat: 87.34%
2. Egyptian cat: 8.12%
3. tiger cat: 3.45%
4. lynx: 0.67%
5. Persian cat: 0.23%
```

## Dependencies

- **Apache Camel 4.4.0**: For file routing and workflow orchestration
- **Camel DJL Component**: Integrates DJL with Apache Camel for ML inference
- **Deep Java Library (DJL) 0.28.0**: Machine learning inference framework
- **MXNet Engine**: Deep learning backend (CPU-optimized for Windows)
- **Pre-trained ResNet Model**: From DJL model zoo (automatically downloaded on first run)

## Notes

- The first run will download the pre-trained model (~100MB), which may take a few minutes
- Supported image formats: `.jpg`, `.jpeg`, `.JPG`, `.JPEG`
- The model is trained on ImageNet dataset (1000 categories)

## License

This is a demonstration project for educational purposes.
