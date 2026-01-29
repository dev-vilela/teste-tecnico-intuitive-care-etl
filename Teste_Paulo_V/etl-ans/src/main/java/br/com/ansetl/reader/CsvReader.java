package br.com.ansetl.reader;

import br.com.ansetl.model.Despesa;
import com.opencsv.CSVReader;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    public static List<Despesa> read(String path) {

        List<Despesa> list = new ArrayList<>();

        try {

            CSVReader reader = new CSVReader(new FileReader(path));
            String[] line;

            reader.readNext(); // pula header

            while ((line = reader.readNext()) != null) {

                String cnpj = line[0];
                String razao = line[1];
                double valor = Double.parseDouble(line[2]);

                list.add(new Despesa(cnpj, razao,
                        "4", "2023", valor));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
