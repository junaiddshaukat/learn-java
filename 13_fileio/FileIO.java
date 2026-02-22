package src.fileio;

import java.io.*;
import java.nio.file.*;
import java.util.List;

/**
 * ============================================
 *  LESSON 1: File I/O
 * ============================================
 * 
 * Two APIs for file I/O:
 * 1. java.io (old — FileReader, BufferedReader, etc.)
 * 2. java.nio (new — Files, Path, etc.) ← Preferred!
 * 
 * C++ equiv: fstream, ifstream, ofstream
 * JS equiv:  fs.readFile, fs.writeFile (Node.js)
 */
public class FileIO {
    public static void main(String[] args) {

        String dir = "src/13_fileio/";   // Relative to where you run java

        // ──────────────────────────────────────
        // 1. WRITE TO FILE (NIO — modern way)
        // ──────────────────────────────────────
        System.out.println("=== Write File (NIO) ===");
        try {
            Path filePath = Path.of(dir + "output.txt");
            // Create parent dirs if needed
            Files.createDirectories(filePath.getParent());
            
            String content = "Hello from Java!\nThis is line 2.\nLine 3 here.";
            Files.writeString(filePath, content);
            System.out.println("File written: " + filePath);
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 2. READ ENTIRE FILE (NIO)
        // ──────────────────────────────────────
        System.out.println("\n=== Read Entire File ===");
        try {
            String content = Files.readString(Path.of(dir + "output.txt"));
            System.out.println("Content:\n" + content);
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 3. READ LINE BY LINE
        // ──────────────────────────────────────
        System.out.println("\n=== Read Line by Line ===");
        try {
            List<String> lines = Files.readAllLines(Path.of(dir + "output.txt"));
            for (int i = 0; i < lines.size(); i++) {
                System.out.println("  Line " + (i + 1) + ": " + lines.get(i));
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 4. APPEND TO FILE
        // ──────────────────────────────────────
        System.out.println("\n=== Append to File ===");
        try {
            Path filePath = Path.of(dir + "output.txt");
            Files.writeString(filePath, "\nAppended line!", StandardOpenOption.APPEND);
            System.out.println("Appended successfully");
            System.out.println("New content:\n" + Files.readString(filePath));
        } catch (IOException e) {
            System.out.println("Append error: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 5. WRITE WITH BUFFEREDWRITER (old way)
        // ──────────────────────────────────────
        System.out.println("\n=== BufferedWriter (old way) ===");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dir + "old_way.txt"))) {
            writer.write("Written with BufferedWriter");
            writer.newLine();
            writer.write("Second line");
            System.out.println("Old-way file written");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 6. READ WITH BUFFEREDREADER (old way)
        // ──────────────────────────────────────
        System.out.println("\n=== BufferedReader (old way) ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(dir + "old_way.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 7. FILE/DIRECTORY OPERATIONS
        // ──────────────────────────────────────
        System.out.println("\n=== File Operations ===");
        try {
            Path path = Path.of(dir + "output.txt");
            
            System.out.println("Exists: " + Files.exists(path));
            System.out.println("Is file: " + Files.isRegularFile(path));
            System.out.println("Is dir: " + Files.isDirectory(path));
            System.out.println("Size: " + Files.size(path) + " bytes");
            System.out.println("Filename: " + path.getFileName());
            System.out.println("Parent: " + path.getParent());
            System.out.println("Absolute: " + path.toAbsolutePath());

            // Copy file
            Path copy = Path.of(dir + "output_copy.txt");
            Files.copy(path, copy, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("File copied!");

            // Delete file
            Files.deleteIfExists(copy);
            System.out.println("Copy deleted!");

            // List files in directory
            System.out.println("\nFiles in directory:");
            try (var stream = Files.list(Path.of(dir))) {
                stream.forEach(p -> System.out.println("  " + p.getFileName()));
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Cleanup demo files
        try {
            Files.deleteIfExists(Path.of(dir + "output.txt"));
            Files.deleteIfExists(Path.of(dir + "old_way.txt"));
        } catch (IOException ignored) {}

        /*
         * ══════════════════════════════════════
         * QUICK REFERENCE:
         * ══════════════════════════════════════
         * Files.readString(path)      → Read entire file
         * Files.readAllLines(path)    → Read as List<String>
         * Files.writeString(path, s)  → Write string to file
         * Files.copy(src, dest)       → Copy file
         * Files.move(src, dest)       → Move/rename file
         * Files.delete(path)          → Delete file
         * Files.exists(path)          → Check if exists
         * Files.createDirectories(p)  → Create dirs
         * Files.list(dir)             → List directory contents
         * Files.walk(dir)             → Recursive traversal
         */
    }
}
