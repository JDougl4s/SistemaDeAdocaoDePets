package repository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class GerenciadorFormulario {

    public void leitorFormulario(){
        try ( FileReader fr = new FileReader("C:\\Users\\newst\\Documents\\Programação\\maratona-java-virado-no-jiraya\\Projeto Pets\\data\\formulario.txt");
              BufferedReader br = new BufferedReader(fr))
        {
            String linha;

            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}