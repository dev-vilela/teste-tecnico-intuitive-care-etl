package br.com.ansetl;

import br.com.ansetl.api.AnsDownloader;
import br.com.ansetl.extract.ZipExtractor;
import br.com.ansetl.service.ConsolidationService;

public class Main {

    public static void main(String[] args) {

        System.out.println("INICIANDO PROCESSO...");

        AnsDownloader.downloadLastTrimesters();

        ZipExtractor.extractAll();

        ConsolidationService.process();

        System.out.println("PROCESSO FINALIZADO COM SUCESSO");
    }
}
