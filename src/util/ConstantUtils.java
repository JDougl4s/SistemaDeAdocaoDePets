package util;

public class ConstantUtils {
    private ConstantUtils() {
    }

    public static final String NAO_INFORMADO = "NÃO INFORMADO";
    public static final String NUMERO_ENDERECO_REGEX = "^(?i)(\\d{1,6}(?:\\s?[-/]?\\s?[a-z0-9]{1,2})?|s/?n)$";
    public static final String REGEX_TEXTO_ALFABETICO = "^(?=.*\\p{L})[\\p{L} '-]+$";
    public static final String CIDADE_BRASIL_REGEX = "^[A-Za-zÀ-ÖØ-öø-ÿ]+(?:[ '\\-][A-Za-zÀ-ÖØ-öø-ÿ]+)*$";
    public static final String PATH_FORMULARIO_TXT =
            "C:\\Users\\newst\\Documents\\Programação\\maratona-java-virado-no-jiraya\\Projeto Pets\\data\\formulario.txt";
}
