package br.com.ansetl.reader;

import br.com.ansetl.model.Despesa;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TxtReader {
    public static List<Despesa> read(String path,
                                     String trimestre,
                                     String ano) {

        List<Despesa> list = new ArrayList<>();

        try {

            List<String> lines =
                    Files.readAllLines(Path.of(path));

            for (int i = 1; i < lines.size(); i++) {

                String[] parts =
                        lines.get(i).split(";");

                String cnpj = parts[0];
                String razao = parts[1];
                double valor =
                        Double.parseDouble(parts[2]);

                list.add(new Despesa(
                        cnpj, razao, trimestre, ano, valor));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
