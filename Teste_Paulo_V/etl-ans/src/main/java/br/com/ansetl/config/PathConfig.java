package br.com.ansetl.config;

import java.nio.file.Path;

public class PathConfig {
    private PathConfig() {}


    public static final Path BASE_DATA =
            Path.of("target/data");

    public static final Path DOWNLOAD_DIR =
            BASE_DATA.resolve("downloads");

    public static final Path EXTRACT_DIR =
            BASE_DATA.resolve("extracted");

    public static final Path OUTPUT_DIR =
            Path.of("target/output");


    public static final Path OPERADORAS_FILE =
            BASE_DATA.resolve("operadoras.csv");

    public static final Path AGGREGATED_FILE =
            OUTPUT_DIR.resolve("despesas_agregadas.csv");
}
