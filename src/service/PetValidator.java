package service;

import exceptions.DadosInvalidoException;
import model.Pet;
import util.StringUtils;

public class PetValidator {
    public static final String REGEX_CARACTERES_PERMITIDOS = "^(?=.*\\p{L})[\\p{L} '-]+$";

    public static String[] validarNomeSobrenome(String nomeCompleto){
        String nomeCompletoFormatado = StringUtils.formatarEspacos(nomeCompleto);

        if (nomeCompletoFormatado.isEmpty()){
            return new String[]{Pet.NAO_INFORMADO,""};
        }
        else if (!nomeCompletoFormatado.matches(REGEX_CARACTERES_PERMITIDOS)) {
            throw new DadosInvalidoException("Erro: Digite apenas letras, acentos e espaços");
        }
        else if (!StringUtils.possuiMinimoDePalavras(nomeCompletoFormatado, 2)) {
            throw new DadosInvalidoException("Erro: Digite nome e sobrenome.");
        }

        return nomeCompletoFormatado.split("\\s+",2);
    }

    public static String validarRaca(String raca){
        String racaFormatado = StringUtils.formatarEspacos(raca);

        if (racaFormatado.isEmpty()){
            return Pet.NAO_INFORMADO;
        }
        else if (!racaFormatado.matches(REGEX_CARACTERES_PERMITIDOS)) {
            throw new DadosInvalidoException("Erro: Digite apenas letras, acentos, hífen e espaços");
        }

        return racaFormatado;
    }
}
