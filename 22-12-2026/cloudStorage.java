
abstract class CloudFile {

    static final double MAX_SIZE = 1000;

    double size;

    CloudFile(double size) {
        this.size = size;
    }

    void validateFile() {
        if (size > 0 && size <= MAX_SIZE) {
            System.out.println("File is valid");
        } else {
            System.out.println("Invalid file size");
        }
    }

    abstract double calculateCost();

    void displayDetails() {
        System.out.println("Storage Size: " + size + " MB");
        System.out.println("Storage Cost: Rs." + calculateCost());
    }
}

class ImageFile extends CloudFile {

    ImageFile(double size) {
        super(size);
    }

    @Override
    double calculateCost() {
        return size * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(double size) {
        super(size);
    }

    @Override
    double calculateCost() {
        return size * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double size) {
        super(size);
    }

    @Override
    double calculateCost() {
        return size * 1;
    }
}

public class cloudStorage {
    public static void main(String[] args) {

        ImageFile image = new ImageFile(100);
        VideoFile video = new VideoFile(200);
        DocumentFile document = new DocumentFile(50);

        System.out.println("Image File");
        image.validateFile();
        image.displayDetails();

        System.out.println("\nVideo File");
        video.validateFile();
        video.displayDetails();

        System.out.println("\nDocument File");
        document.validateFile();
        document.displayDetails();
    }
}
