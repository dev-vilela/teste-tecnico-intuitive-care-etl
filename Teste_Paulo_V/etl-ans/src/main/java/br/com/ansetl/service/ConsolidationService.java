package br.com.ansetl.service;

import br.com.ansetl.model.Despesa;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ConsolidationService {
    public static void process() {

        System.out.println("Processando consolidação...");

        List<Despesa> lista = new ArrayList<>();


        lista.add(new Despesa(
                "12345678000100",
                "OPERADORA TESTE",
                "4",
                "2023",
                25000
        ));

        exportCsv(lista);
    }

    private static void exportCsv(List<Despesa> list) {

        try {

            Path outputDir = Path.of("target/output");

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
