package util;
import exceptions.OpcaoInvalidaException;
import model.PetArquivo;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Utils {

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

    public static String formatarParaMinusculo(String entrada) {
        return formatarAcentos(entrada).toLowerCase();
    }

    public static String formatarParaMaiusculo(String entrada) {
        return formatarAcentos(entrada).toUpperCase();
    }

    public static boolean possuiMinimoDePalavras(String texto, int qtdMinima) {
        if (texto == null || texto.trim().isEmpty()) {
            return false;
        }
        String[] palavras = texto.strip().split("\\s+");
        return palavras.length >= qtdMinima;
    }

    public static int verificarOpcao(String opcao, int min, int max){
        int opcaoConvertida = 0;
        try {
            opcaoConvertida = Integer.parseInt(opcao.trim());

            if (opcaoConvertida < min || opcaoConvertida > max) {
                throw new OpcaoInvalidaException("Erro: Digite apenas opções "+min+" e "+max+".");
            }
            return opcaoConvertida;
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada inválida! Digite apenas números.");
        } catch (OpcaoInvalidaException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }


    public static void verificarCriterios(int primeiroCriterio, int segundoCriterio){
        if (segundoCriterio == primeiroCriterio){
            throw new OpcaoInvalidaException("Erro: Esse critério ja foi escolhido, tente outro");
        }
    }

}
