package util;

import java.text.Normalizer;

public class FormatadorEntrada {

    public static String formatarEspacos(String entrada){
        if(entrada == null){
            return "";
        }
        return entrada.strip().replaceAll("\\s+", " ");
    }

    public static String formatarDecimal(String entrada){
        return formatarEspacos(entrada).replace(',','.');
    }

    public static String formatarAcentos(String entrada){
        String entradaFormatada = Normalizer.normalize(formatarEspacos(entrada), Normalizer.Form.NFD);
        return entradaFormatada.replaceAll("\\p{M}","");
    }

    public static String formatarParaBusca(String entrada){
        return formatarAcentos(entrada).toLowerCase();
    }

    public static String formatarParaArquivo(String entrada){
        return formatarAcentos(entrada).replaceAll("\\s+","").toUpperCase();
    }
}
