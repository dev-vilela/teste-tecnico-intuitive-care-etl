package br.com.ansetl.extract;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.zip.*;

public class ZipExtractor {

        public static void extractAll() {

            try {

                System.out.println("Extraindo arquivos ZIP...");

                Path extractDir = Path.of("target/data/extracted");
                Files.createDirectories(extractDir);

                ZipInputStream zip =
                        new ZipInputStream(
                                new FileInputStream("target/data/downloads/dados.zip"));

                ZipEntry entry;

                while ((entry = zip.getNextEntry()) != null) {

                    Path filePath = extractDir.resolve(entry.getName());

                    if (!entry.isDirectory()) {
                        Files.copy(zip, filePath, StandardCopyOption.REPLACE_EXISTING);
                    }
                }

                zip.close();

                System.out.println("Extração finalizada.");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
}
