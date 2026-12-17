package util;

import java.time.format.DateTimeFormatter;

public class ConstantUtils {
    private ConstantUtils() {
    }

    //PADRAO
    public static final String NAO_INFORMADO = "NÃO INFORMADO";
    public static final DateTimeFormatter FORMATO_DATA_HORA_COMPACTO =
            DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmm");

    //REGEX
    public static final String REGEX_PREFIXO_NUMERICO = "^\\d+\\s*-\\s*";
    public static final String NUMERO_ENDERECO_REGEX = "^(?i)(\\d{1,6}(?:\\s?[-/]?\\s?[a-z0-9]{1,2})?|s/?n)$";
    public static final String REGEX_TEXTO_ALFABETICO = "^(?=.*\\p{L})[\\p{L} '-]+$";
    public static final String REGEX_NOME = "^(?=.*\\p{L})[\\p{L} ]+$";
    public static final String REGEX_RACA = "^(?=.*\\p{L})[\\p{L} -]+$";
    public static final String CIDADE_BRASIL_REGEX = "^[A-Za-zÀ-ÖØ-öø-ÿ]+(?:[ '\\-][A-Za-zÀ-ÖØ-öø-ÿ]+)*$";

    //PATH
    public static final String PATH_FORMULARIO_TXT = "data/formulario.txt";
    public static final String PATH_PETS_CADASTRADOS = "petsCadastrados";

}