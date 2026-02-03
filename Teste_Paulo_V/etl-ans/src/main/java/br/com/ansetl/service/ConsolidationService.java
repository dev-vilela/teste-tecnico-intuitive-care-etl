package br.com.ansetl.service;

import br.com.ansetl.config.PathConfig;
import br.com.ansetl.model.Despesa;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class ConsolidationService {

    public static List<Despesa> processAndReturn() {

        System.out.println("Iniciando consolidação dos últimos trimestres...");

        List<Despesa> despesas = new ArrayList<>();

        try {

            List<Path> arquivosRecentes = getLastThreeFiles();

            for (Path file : arquivosRecentes) {
                despesas.addAll(readCsv(file));
            }

            exportCsv(despesas);

            System.out.println("Total registros consolidados: " + despesas.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return despesas;
    }

    // BUSCA OS 3 ÚLTIMOS TRIMESTRES
    private static List<Path> getLastThreeFiles() throws IOException {

        return Files.list(PathConfig.EXTRACT_DIR)
                .filter(path -> path.toString().endsWith(".csv"))
                .sorted((a, b) ->
                        extractYearQuarter(b).compareTo(extractYearQuarter(a)))
                .limit(3)
                .collect(Collectors.toList());
    }

    private static String extractYearQuarter(Path path) {

        String name = path.getFileName().toString();

        String trimestre = name.substring(0, 1);
        String ano = name.substring(2, 6);

        return ano + trimestre;
    }

    // LEITURA CSV ANS
    private static List<Despesa> readCsv(Path path) {

        List<Despesa> lista = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {

                if (header) {
                    header = false;
                    continue;
                }

                String[] fields = line.split(";");

                if (fields.length < 5) continue;

                Despesa despesa = new Despesa(
                        fields[0],
                        fields[1],
                        fields[2],
                        fields[3],
                        Double.parseDouble(fields[4].replace(",", "."))
                );

                lista.add(despesa);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // EXPORTAÇÃO CSV CONSOLIDADO
    private static void exportCsv(List<Despesa> list) {

        try {

            Files.createDirectories(PathConfig.OUTPUT_DIR);

            Path filePath =
                    PathConfig.OUTPUT_DIR.resolve("consolidado_despesas.csv");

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
