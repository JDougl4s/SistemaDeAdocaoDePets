package service;

import exceptions.DadosInvalidoException;
import exceptions.OpcaoInvalidaException;
import util.Utils;

public class FiltrosValidator {

    public static String validarFiltroPeso(String valor){
        String filtroPeso = Utils.formatarDecimal(valor);
        if (filtroPeso.isEmpty()) {
            throw new OpcaoInvalidaException("Erro: Entrada vazia! Digite novamente.");
        }

        double peso;
        try {
            peso = Double.parseDouble(filtroPeso);

        } catch (NumberFormatException e) {
            throw new DadosInvalidoException("Erro: Digite um valor numérico válido para o peso.");
        }

        if (!(peso >= 0.5 && peso <= 60)) {
            throw new DadosInvalidoException("Erro: O peso deve estar entre 0.5 kg e 60 kg.");
        }

        return peso +"kg";
    }

    public static String validarFiltroIdade(String valor){
        String idadeFormatado = Utils.formatarDecimal(valor);

        if (idadeFormatado.isEmpty()) {
            throw new OpcaoInvalidaException("Erro: Entrada vazia! Digite novamente.");
        }

        double idade;
        try {
            idade = Double.parseDouble(idadeFormatado);

        } catch (NumberFormatException e) {
            throw new DadosInvalidoException("Erro: Digite um valor numérico válido para idade.");
        }

        if (!(idade > 0 && idade <= 20)) {
            throw new DadosInvalidoException("Erro: A idade deve ser maior que 0 e de no máximo 20 anos.");
        }

        return idade+" anos";
    }

}
