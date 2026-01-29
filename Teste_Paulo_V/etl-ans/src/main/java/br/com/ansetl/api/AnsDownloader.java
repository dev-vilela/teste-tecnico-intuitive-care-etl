package br.com.ansetl.api;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class AnsDownloader {

    private static final String FILE_URL =
            "https://dadosabertos.ans.gov.br/FTP/PDA/demonstracoes_contabeis/2023/4T2023.zip";

    private static final String OUTPUT_PATH =
            "target/data/downloads/dados.zip";

    public static void downloadLastTrimesters() {

        try {

            System.out.println("Baixando arquivos da ANS.GOV.BR");

            Path downloadDir = Path.of("target/data/downloads");
            Files.createDirectories(downloadDir);

            OkHttpClient client = new OkHttpClient();

            Request request = new Request.Builder()
                    .url(FILE_URL)
                    .build();

            Response response = client.newCall(request).execute();

            InputStream input = response.body().byteStream();
            FileOutputStream output = new FileOutputStream(OUTPUT_PATH);

            input.transferTo(output);

            output.close();
            input.close();

            System.out.println("Download concluído.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

