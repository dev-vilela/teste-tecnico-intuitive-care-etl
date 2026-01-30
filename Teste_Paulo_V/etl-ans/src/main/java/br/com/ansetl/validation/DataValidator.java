package br.com.ansetl.validation;

import br.com.ansetl.model.Despesa;

import java.util.List;
import java.util.stream.Collectors;

public class DataValidator {

    public static List<Despesa> filterValid(List<Despesa> despesas) {

        return despesas.stream()
                .filter(d ->
                        isCnpjValido(d.getCnpj()) &&
                                isRazaoValida(d.getRazaoSocial()) &&
                                isValorValido(d.getValor())
                )
                .collect(Collectors.toList());
    }

    public static boolean isRazaoValida(String razao) {
        return razao != null && !razao.trim().isEmpty();
    }

    public static boolean isValorValido(double valor) {
        return valor > 0;
    }

    public static boolean isCnpjValido(String cnpj) {

        cnpj = cnpj.replaceAll("[^0-9]", "");

        if (cnpj.length() != 14) return false;

        int[] peso1 = {5,4,3,2,9,8,7,6,5,4,3,2};
        int[] peso2 = {6,5,4,3,2,9,8,7,6,5,4,3,2};

        try {

            int soma = 0;
            for (int i = 0; i < 12; i++) {
                soma += (cnpj.charAt(i) - '0') * peso1[i];
            }

            int dig1 = soma % 11 < 2 ? 0 : 11 - (soma % 11);

            soma = 0;
            for (int i = 0; i < 13; i++) {
                soma += (cnpj.charAt(i) - '0') * peso2[i];
            }

            int dig2 = soma % 11 < 2 ? 0 : 11 - (soma % 11);

            return dig1 == (cnpj.charAt(12) - '0')
                    && dig2 == (cnpj.charAt(13) - '0');

        } catch (Exception e) {
            return false;
        }
    }

}
