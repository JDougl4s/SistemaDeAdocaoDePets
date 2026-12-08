package util;

import java.text.Normalizer;

public class StringUtils {

    public static String formatarEspacos(String entrada) {
        if (entrada == null) {
            return "";
        }
        return entrada.strip().replaceAll("\\s+", " ");
    }

    public static String formatarDecimal(String entrada) {
        return formatarEspacos(entrada).replace(',', '.');
    }

    public static String formatarAcentos(String entrada) {
        String entradaFormatada = Normalizer.normalize(formatarEspacos(entrada), Normalizer.Form.NFD);
        return entradaFormatada.replaceAll("\\p{M}", "");
    }

    public static String formatarParaBuscaEmMinusculo(String entrada) {
        return formatarAcentos(entrada).toLowerCase();
    }

    public static String formatarParaBuscaEmMaiusculo(String entrada) {
        return formatarAcentos(entrada).toUpperCase();
    }

    public static String formatarParaArquivo(String entrada) {
        return formatarAcentos(entrada).replaceAll("\\s+", "").toUpperCase();
    }

    public static boolean possuiMinimoDePalavras(String texto, int qtdMinima) {
        if (texto == null || texto.trim().isEmpty()) {
            return false;
        }
        String[] palavras = texto.strip().split("\\s+");
        return palavras.length >= qtdMinima;
    }
}
