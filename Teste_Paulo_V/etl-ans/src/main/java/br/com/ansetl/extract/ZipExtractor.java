package br.com.ansetl.extract;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.zip.*;

public class ZipExtractor {


    private static final Path DOWNLOAD_DIR =
            Path.of("target/data/downloads");

    private static final Path EXTRACT_DIR =
            Path.of("target/data/extracted");

    public static void extractAll() {

        try {

            Files.createDirectories(EXTRACT_DIR);

            Files.list(DOWNLOAD_DIR)
                    .filter(f -> f.toString().endsWith(".zip"))
                    .forEach(zipFile -> {

                        try {

                            ZipInputStream zip =
                                    new ZipInputStream(
                                            new FileInputStream(zipFile.toFile()));

                            ZipEntry entry;

                            while ((entry = zip.getNextEntry()) != null) {

                                if (!entry.isDirectory()) {

                                    Path outputFile =
                                            EXTRACT_DIR.resolve(entry.getName());

                                    Files.copy(zip, outputFile,
                                            StandardCopyOption.REPLACE_EXISTING);
                                }
                            }

                            zip.close();

                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
