package br.com.ansetl.enrich;

import br.com.ansetl.config.PathConfig;
import br.com.ansetl.model.Despesa;
import br.com.ansetl.model.Operadora;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OperatorEnricher {

    public static Map<String, Operadora> loadCadastro() {

        Map<String, Operadora> map = new HashMap<>();

        try {

            List<String> lines =
                    Files.readAllLines(PathConfig.OPERADORAS_FILE);

            for (int i = 1; i < lines.size(); i++) {

                String[] parts = lines.get(i).split(";");

                String registro = parts[0];
                String cnpj = parts[2];
                String modalidade = parts[4];
                String uf = parts[5];

                map.putIfAbsent(cnpj,
                        new Operadora(cnpj, registro, modalidade, uf));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return map;
    }

    public static void enrich(List<Despesa> despesas,
                              Map<String, Operadora> cadastro) {

        for (Despesa d : despesas) {

            Operadora op = cadastro.get(d.getCnpj());

            if (op != null) {
                d.setRegistroANS(op.getRegistroANS());
                d.setModalidade(op.getModalidade());
                d.setUf(op.getUf());
            } else {
                d.setRegistroANS("NA");
                d.setModalidade("NA");
                d.setUf("NA");
            }
        }
    }
}
