package service;

import exceptions.DadosInvalidoException;
import util.ConstantUtils;
import util.StringUtils;

public class EnderecoValidator {

    public static String validarRua(String ruaIn) {
        String ruaFormatada = StringUtils.formatarEspacos(ruaIn);

        if (ruaFormatada.isEmpty()) {
            throw new DadosInvalidoException("Erro: A rua é obrigatória.");
        }

        return ruaFormatada;
    }

    public static String validarNumero(String numeroIn) {
        String numeroFormatado = StringUtils.formatarEspacos(numeroIn);

        if (numeroFormatado.isEmpty()) {
            return ConstantUtils.NAO_INFORMADO;
        }
        if (!numeroFormatado.matches(ConstantUtils.NUMERO_ENDERECO_REGEX)) {
            throw new DadosInvalidoException("Erro: Número inválido. Exemplos aceitos: 123, 123A, 123-B, 123/2 ou S/N");
        }

        return numeroFormatado;
    }

    public static String validarCidade(String cidadeIn) {
        String cidadeFormatada = StringUtils.formatarEspacos(cidadeIn);

        if (cidadeFormatada.isEmpty()) {
            throw new DadosInvalidoException("Erro: A Cidade é obrigatória.");
        }
        if (!cidadeFormatada.matches(ConstantUtils.CIDADE_BRASIL_REGEX)) {
            throw new DadosInvalidoException("Erro: Nome de cidade inválido. Use apenas letras, espaços, hífen ou apóstrofo.");
        }

        return cidadeFormatada;
    }
}
