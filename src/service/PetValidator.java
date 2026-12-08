package service;

import exceptions.DadosInvalidoException;
import model.Pet;
import util.StringUtils;

public class PetValidator {
    public static final String REGEX_CARACTERES_PERMITIDOS = "^(?=.*\\p{L})[\\p{L} '-]+$";

    public static String[] validarNomeSobrenome(String nomeCompletoIn) {
        String nomeCompletoFormatado = StringUtils.formatarEspacos(nomeCompletoIn);

        if (nomeCompletoFormatado.isEmpty()) {
            return new String[]{Pet.NAO_INFORMADO, ""};
        } else if (!nomeCompletoFormatado.matches(REGEX_CARACTERES_PERMITIDOS)) {
            throw new DadosInvalidoException("Erro: Digite apenas letras, acentos e espaços");
        } else if (!StringUtils.possuiMinimoDePalavras(nomeCompletoFormatado, 2)) {
            throw new DadosInvalidoException("Erro: Digite nome e sobrenome.");
        }

        return nomeCompletoFormatado.split("\\s+", 2);
    }

    public static String validarRaca(String racaIn) {
        String racaFormatado = StringUtils.formatarEspacos(racaIn);

        if (racaFormatado.isEmpty()) {
            return Pet.NAO_INFORMADO;
        } else if (!racaFormatado.matches(REGEX_CARACTERES_PERMITIDOS)) {
            throw new DadosInvalidoException("Erro: Digite apenas letras, acentos, hífen e espaços");
        }

        return racaFormatado;
    }

    public static String validarPeso(String pesoIn) {
        String pesoFormatado = StringUtils.formatarDecimal(pesoIn);

        if (pesoFormatado.isEmpty()) {
            return Pet.NAO_INFORMADO;
        }

        double peso;
        try {
            peso = Double.parseDouble(pesoFormatado);

        } catch (NumberFormatException e) {
            throw new DadosInvalidoException("Erro: Digite um valor numérico válido para o peso.");
        }

        if (!(peso >= 0.5 && peso <= 60)) {
            throw new DadosInvalidoException("Erro: O peso deve estar entre 0.5 kg e 60 kg.");
        }

        return String.valueOf(peso);
    }
}
