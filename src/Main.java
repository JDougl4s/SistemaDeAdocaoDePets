import repository.GerenciadorFormulario;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GerenciadorFormulario form = new GerenciadorFormulario();
        Scanner sc = new Scanner(System.in);

        form.leitorFormulario();
    }
}
