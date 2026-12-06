package service;

import exceptions.DadosInvalidoException;
import model.Pet;
import util.StringUtils;

public class PetValidator {

    public static String[] validarNomeSobrenome(String nomeCompleto){
        String nomeCompletoFormatado = StringUtils.formatarEspacos(nomeCompleto);

        if (nomeCompletoFormatado.isEmpty()){
            return new String[]{Pet.NAO_INFORMADO,""};
        }
        else if (!nomeCompletoFormatado.matches("^[\\p{L} ]+$")) {
            throw new DadosInvalidoException("Erro: Digite apenas letras, acentos e espaços");
        }
        else if (!StringUtils.possuiMinimoDePalavras(nomeCompletoFormatado, 2)) {
            throw new DadosInvalidoException("Erro: Digite nome e sobrenome.");
        }

        return nomeCompletoFormatado.split("\\s+",2);
    }
}
