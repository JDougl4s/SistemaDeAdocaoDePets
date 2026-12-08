package service;

import enums.SexoPet;
import enums.TipoPet;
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

    public static String validarIdade(String idadeIn) {
        String idadeFormatado = StringUtils.formatarDecimal(idadeIn);

        if (idadeFormatado.isEmpty()) {
            return Pet.NAO_INFORMADO;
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

        return String.valueOf(idade);
    }

    public static TipoPet validarTipoPet(String tipoIn) {
        String tipoFormatado = StringUtils.formatarParaBuscaEmMaiusculo(tipoIn);

        if (tipoFormatado.isEmpty()) {
            throw new DadosInvalidoException("Erro: O Tipo do pet é obrigatório.");
        }

        TipoPet tipo = TipoPet.buscarPorDescricao(tipoFormatado);

        if (tipo == null) {
            throw new DadosInvalidoException("Erro: São aceitos somente Cachorros e Gatos.");
        }
        return tipo;
    }

    public static SexoPet validarSexoPet(String sexoIn) {
        String sexoFormatado = StringUtils.formatarParaBuscaEmMaiusculo(sexoIn);

        if (sexoFormatado.isEmpty()) {
            throw new DadosInvalidoException("Erro: O Sexo do pet é obrigatório.");
        }

        SexoPet sexo = SexoPet.buscarPorDescricao(sexoFormatado);

        if (sexo == null) {
            throw new DadosInvalidoException("Erro: São aceitos somente Macho e Fêmea.");
        }
        return sexo;
    }
}
