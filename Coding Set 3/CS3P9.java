import java.io.FileNotFoundException;
import java.io.IOException;

class FileProcessor {
    public void process() throws IOException {
        System.out.println("Processing generic file...");
    }

    public void process(String filename) throws IOException {
        System.out.println("Processing file: " + filename);
    }

    public void process(String filename, String mode) throws IOException {
        System.out.println("Processing file: " + filename + " in mode: " + mode);
    }
}

class TextProcessor extends FileProcessor {
    @Override
    public void process() throws FileNotFoundException {
        System.out.println("Processing text file (throws narrower FileNotFoundException)...");
    }
}

class ImageProcessor extends FileProcessor {
    @Override
    public void process() {
        System.out.println("Processing image file (throws no checked exception)...");
    }
}

public class CS3P9 {
    public static void main(String[] args) {
        FileProcessor[] processors = {
            new FileProcessor(),
            new TextProcessor(),
            new ImageProcessor()
        };

        for (FileProcessor fp : processors) {
            try {
                fp.process();
            } catch (IOException e) {
                System.out.println("Caught IOException: " + e.getMessage());
            }
        }

        try {
            processors[1].process("notes.txt", "UTF-8");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
