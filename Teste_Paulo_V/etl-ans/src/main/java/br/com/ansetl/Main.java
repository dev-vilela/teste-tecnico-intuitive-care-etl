package br.com.ansetl;

import br.com.ansetl.aggregate.AggregationService;
import br.com.ansetl.api.AnsDownloader;
import br.com.ansetl.enrich.OperatorEnricher;
import br.com.ansetl.extract.ZipExtractor;
import br.com.ansetl.model.Despesa;
import br.com.ansetl.model.Operadora;
import br.com.ansetl.service.ConsolidationService;
import br.com.ansetl.validation.DataValidator;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println("INICIANDO PROCESSO...");

        AnsDownloader.downloadLastTrimesters();
        ZipExtractor.extractAll();

        List<Despesa> despesas =
                ConsolidationService.processAndReturn();

        despesas = DataValidator.filterValid(despesas);

        Map<String, Operadora> cadastro =
                OperatorEnricher.loadCadastro();

        OperatorEnricher.enrich(despesas, cadastro);

        AggregationService.aggregate(despesas);

        System.out.println("PIPELINE FINALIZADO COM SUCESSO");
    }
}
