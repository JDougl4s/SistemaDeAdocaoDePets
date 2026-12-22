package service;

import util.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuInterface {
    public static List<Integer> menuCriterios(Scanner sc) {
        List<Integer> opcoesEscolhidas = new ArrayList<>();

        boolean loop = true;
        while (loop) {
            System.out.println("=====================================================");
            System.out.println("1. Cachorro | 2. Gato (CRITÉRIO OBRIGATÓRIO)");
            System.out.print("Escolha um desses critérios: ");
            int criterioObrigatorio = StringUtils.verificarOpcao(sc.nextLine(), 1, 2);

            if (criterioObrigatorio != -1) {
                loop = false;
                opcoesEscolhidas.add(criterioObrigatorio);
            }
        }

        loop = true;
        while (loop) {
            System.out.println("=====================================================");
            System.out.println("1º Critério ( 0 - Sim | 1 - Nao ): ");
            System.out.print("Deseja continuar? ");
            int opcaoContinuar = StringUtils.verificarOpcao(sc.nextLine(), 0, 1);

            if (opcaoContinuar != -1) {
                loop = false;

                if (opcaoContinuar == 0) {
                    loop = true;
                    while (loop) {
                        System.out.println("==================== 1º Critério ====================");
                        System.out.println("1 - Nome ou Sobrenome");
                        System.out.println("2 - Sexo");
                        System.out.println("3 - Idade");
                        System.out.println("4 - Peso");
                        System.out.println("5 - Raça");
                        System.out.println("6 - Endereço");
                        System.out.print("Escolha um desses critérios: ");
                        int primeiroCriterio = StringUtils.verificarOpcao(sc.nextLine(), 1, 6);

                        if (primeiroCriterio != -1) {
                            loop = false;
                            opcoesEscolhidas.add(primeiroCriterio);
                        }
                    }

                } else {
                    return opcoesEscolhidas;
                }


                loop = true;
                while (loop) {
                    System.out.println("=====================================================");
                    System.out.println("2º Critério ( 0 - Sim | 1 - Nao ): ");
                    System.out.print("Deseja continuar? ");
                    opcaoContinuar = StringUtils.verificarOpcao(sc.nextLine(), 0, 1);

                    if (opcaoContinuar != -1) {
                        loop = false;

                        if (opcaoContinuar == 0) {
                            loop = true;
                            while (loop) {
                                System.out.println("==================== 2º Critério ====================");
                                System.out.println("1 - Nome ou Sobrenome");
                                System.out.println("2 - Sexo");
                                System.out.println("3 - Idade");
                                System.out.println("4 - Peso");
                                System.out.println("5 - Raça");
                                System.out.println("6 - Endereço");
                                System.out.print("Escolha um desses critérios: ");
                                int segundoCriterio = StringUtils.verificarOpcao(sc.nextLine(), 1, 6);

                                if (segundoCriterio != -1) {
                                    loop = false;
                                    opcoesEscolhidas.add(segundoCriterio);
                                }
                            }
                        } else {
                            return opcoesEscolhidas;
                        }
                    }
                }
            }
        }
        return opcoesEscolhidas;
    }
}

