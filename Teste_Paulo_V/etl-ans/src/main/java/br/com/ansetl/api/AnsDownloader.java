package br.com.ansetl.api;

import br.com.ansetl.config.PathConfig;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class AnsDownloader {

    private static final String BASE_URL =
            "https://dadosabertos.ans.gov.br/FTP/PDA/demonstracoes_contabeis/";

    private static final Path DOWNLOAD_DIR =
            PathConfig.DOWNLOAD_DIR;

    public static void downloadLastTrimesters() {

        try {

            Files.createDirectories(DOWNLOAD_DIR);

            int ano = 2025;
            int trimestre = 3;

            OkHttpClient client = new OkHttpClient();

            System.out.println("Baixando últimos 3 trimestres...");

            for (int i = 0; i < 3; i++) {

                String fileName = trimestre + "T" + ano + ".zip";

                String url =
                        BASE_URL + ano + "/" + fileName;

                Path outputFile =
                        DOWNLOAD_DIR.resolve(fileName);

                System.out.println("Baixando: " + fileName);

                Request request = new Request.Builder()
                        .url(url)
                        .build();

                Response response =
                        client.newCall(request).execute();

                InputStream input =
                        response.body().byteStream();

                FileOutputStream output =
                        new FileOutputStream(outputFile.toFile());

                input.transferTo(output);

                input.close();
                output.close();

                trimestre--;

                if (trimestre == 0) {
                    trimestre = 4;
                    ano--;
                }
            }

            System.out.println("Download dos 3 trimestres finalizado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

