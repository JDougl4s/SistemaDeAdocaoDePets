package repository;

import util.ConstantUtils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorFormulario {

    public static List<String> leitorFormulario() {
        List<String> perguntas = new ArrayList<>();
        try (FileReader fr = new FileReader(ConstantUtils.PATH_FORMULARIO_TXT);
             BufferedReader br = new BufferedReader(fr)) {
            String linha;

            while ((linha = br.readLine()) != null) {
                if (!linha.isBlank()) {
                    perguntas.add(linha);

                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Não foi possível ler o arquivo de formulário...", e);
        }
        return perguntas;   
    }
}