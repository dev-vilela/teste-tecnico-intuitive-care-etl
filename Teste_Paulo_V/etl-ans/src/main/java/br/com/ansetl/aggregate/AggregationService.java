package br.com.ansetl.aggregate;

import br.com.ansetl.config.PathConfig;
import br.com.ansetl.model.AggregatedDespesa;
import br.com.ansetl.model.Despesa;

import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AggregationService {

    public static void aggregate(List<Despesa> despesas) {

        Map<String, List<Despesa>> grouped =
                despesas.stream()
                        .collect(Collectors.groupingBy(
                                d -> d.getRazaoSocial() + "_" + d.getUf()));

        List<AggregatedDespesa> result = new ArrayList<>();

        for (String key : grouped.keySet()) {

            List<Despesa> list = grouped.get(key);

            double total =
                    list.stream().mapToDouble(Despesa::getValor).sum();

            double media =
                    list.stream().mapToDouble(Despesa::getValor).average().orElse(0);

            double desvio =
                    Math.sqrt(
                            list.stream()
                                    .mapToDouble(d -> Math.pow(d.getValor() - media, 2))
                                    .average().orElse(0)
                    );

            String[] split = key.split("_");

            result.add(new AggregatedDespesa(
                    split[0],
                    split[1],
                    total,
                    media,
                    desvio
            ));
        }

        result.sort(Comparator.comparing(AggregatedDespesa::getTotal).reversed());

        export(result);
    }

    private static void export(List<AggregatedDespesa> list) {

        try {

            Path dir = PathConfig.OUTPUT_DIR;
            Files.createDirectories(dir);

            FileWriter writer =
                    new FileWriter(PathConfig.AGGREGATED_FILE.toFile());

            writer.write("RazaoSocial,UF,Total,Media,DesvioPadrao\n");

            for (AggregatedDespesa a : list) {
                writer.write(a.toCsv());
                writer.write("\n");
            }

            writer.close();

            System.out.println("AGREGAÇÃO FINAL GERADA.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
