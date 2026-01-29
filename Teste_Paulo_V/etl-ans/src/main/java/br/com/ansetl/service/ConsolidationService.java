package br.com.ansetl.service;

import br.com.ansetl.model.Despesa;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ConsolidationService {
    private static final String INPUT_DIR = "target/data/extracted";
    private static final String OUTPUT_DIR = "target/output";

    public static void process() {

        System.out.println("Iniciando consolidação dos últimos trimestres...");

        try {

            List<Path> arquivosRecentes = getLastThreeFiles();

            List<Despesa> despesas = new ArrayList<>();

            for (Path file : arquivosRecentes) {
                despesas.addAll(readCsv(file));
            }

            exportCsv(despesas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // OS 3 ARQUIVOS MAIS RECENTES

    private static List<Path> getLastThreeFiles() throws IOException {

        return Files.list(Paths.get(INPUT_DIR))
                .filter(path -> path.toString().endsWith(".csv"))
                .sorted(Comparator.comparing(Path::getFileName).reversed())
                .limit(3)
                .collect(Collectors.toList());
    }


    // LEITURA CSV REAL DA ANS

    private static List<Despesa> readCsv(Path path) {

        List<Despesa> lista = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line;
            boolean isHeader = true;

            while ((line = reader.readLine()) != null) {

                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] fields = line.split(";");

                Despesa despesa = new Despesa(
                        fields[0], // CNPJ
                        fields[1],// Razão social
                        fields[2],// Trimestre
                        fields[3],// Ano
                        Double.parseDouble(fields[4].replace(",", "."))
                );

                lista.add(despesa);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // EXPORTA CSV FINAL
    private static void exportCsv(List<Despesa> list) {

        try {

            Path outputDir = Path.of(OUTPUT_DIR);

            if (!Files.exists(outputDir)) {
                Files.createDirectories(outputDir);
            }

            Path filePath = outputDir.resolve("consolidado_despesas.csv");

            try (FileWriter writer = new FileWriter(filePath.toFile())) {

                writer.write("CNPJ,RazaoSocial,Trimestre,Ano,Valor\n");

                for (Despesa d : list) {

                    if (d.getValor() > 0) {
                        writer.write(d.toCsv());
                        writer.write("\n");
                    }
                }
            }

            System.out.println("CSV FINAL GERADO COM SUCESSO!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
