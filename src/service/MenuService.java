package service;

import exceptions.DadosInvalidoException;
import exceptions.OpcaoInvalidaException;
import util.Utils;

import java.util.*;

public class MenuService {
    public static Map<Integer, String> menuCriterios(Scanner sc) {
        Map<Integer, String> filtros = new LinkedHashMap<>();


        boolean continuar = true;
        while (continuar) {
            System.out.println("=====================================================");
            System.out.println("1. Cachorro | 2. Gato (CRITÉRIO OBRIGATÓRIO)");
            System.out.print("Escolha um desses critérios: ");
            int criterioObrigatorio = Utils.verificarOpcao(sc.nextLine(), 1, 2);

            if (criterioObrigatorio != -1) {
                continuar = false;
                if (criterioObrigatorio == 1) {
                    filtros.put(0, "Cachorro");
                } else {
                    filtros.put(0, "Gato");
                }
            }
        }

        continuar = true;
        while (continuar) {
            System.out.println("=====================================================");
            System.out.println("1º Critério ( 0 - Sim | 1 - Nao ): ");
            System.out.print("Deseja continuar? ");
            int resposta = Utils.verificarOpcao(sc.nextLine(), 0, 1);

            if (resposta != -1) {
                continuar = false;
                int criterio1 = 0;
                if (resposta == 0) {

                    continuar = true;
                    while (continuar) {
                        System.out.println("==================== 1º Critério ====================");
                        System.out.println("1 - Nome ou Sobrenome");
                        System.out.println("2 - Sexo");
                        System.out.println("3 - Idade");
                        System.out.println("4 - Peso");
                        System.out.println("5 - Raça");
                        System.out.println("6 - Endereço");
                        System.out.print("Escolha um desses critérios: ");
                        criterio1 = Utils.verificarOpcao(sc.nextLine(), 1, 6);

                        if (criterio1 != -1) {
                            continuar = false;
                            String valor1 = valorCriterio(criterio1, sc);
                            filtros.put(criterio1, valor1);
                        }
                    }

                } else {
                    return filtros;
                }

                int criterio2;
                continuar = true;
                while (continuar) {
                    System.out.println("=====================================================");
                    System.out.println("2º Critério ( 0 - Sim | 1 - Nao ): ");
                    System.out.print("Deseja continuar? ");
                    resposta = Utils.verificarOpcao(sc.nextLine(), 0, 1);

                    if (resposta != -1) {
                        continuar = false;

                        if (resposta == 0) {
                            continuar = true;
                            while (continuar) {
                                System.out.println("==================== 2º Critério ====================");
                                System.out.println("1 - Nome ou Sobrenome");
                                System.out.println("2 - Sexo");
                                System.out.println("3 - Idade");
                                System.out.println("4 - Peso");
                                System.out.println("5 - Raça");
                                System.out.println("6 - Endereço");
                                System.out.print("Escolha um desses critérios: ");
                                criterio2 = Utils.verificarOpcao(sc.nextLine(), 1, 6);

                                if (criterio2 != -1) {
                                    try {
                                        Utils.verificarCriterios(criterio1, criterio2);
                                        continuar = false;
                                        String valor2 = valorCriterio(criterio2, sc);
                                        filtros.put(criterio2, valor2);
                                    } catch (OpcaoInvalidaException e) {
                                        System.out.println(e.getMessage());
                                    }
                                }
                            }
                        } else {
                            return filtros;
                        }
                    }
                }
            }
        }

        return filtros;
    }


    public static void menuAlterar(){

    }


    private static String valorCriterio(int criterio, Scanner sc) {

        boolean solicitarNovamente = true;
        String valor = "";
        while (solicitarNovamente) {
            try {
                if (criterio == 1) {
                    System.out.print("Digite o Nome ou Sobrenome do pet: ");
                    valor = sc.nextLine().trim();
                } else if (criterio == 2) {
                    System.out.print("Digite o Sexo (Macho/Fêmea) do pet: ");
                    valor = sc.nextLine().trim();
                } else if (criterio == 3) {
                    System.out.print("Digite a Idade (em anos) do pet: ");
                    valor = FiltrosValidator.validarFiltroIdade(sc.nextLine().trim());
                } else if (criterio == 4) {
                    System.out.print("Digite o Peso (em Kg) do pet: ");
                    valor = FiltrosValidator.validarFiltroPeso(sc.nextLine().trim());
                } else if (criterio == 5) {
                    System.out.print("Digite a Raça do pet: ");
                    valor = sc.nextLine().trim();
                } else if (criterio == 6) {
                    System.out.print("Digite o Endereço (rua, número ou cidade) do pet: ");
                    valor = sc.nextLine().trim();
                }

                if (valor.isBlank()) {
                    System.out.println("Erro: Entrada vazia! Digite novamente.");
                } else {
                    solicitarNovamente = false;
                }

            } catch (OpcaoInvalidaException | DadosInvalidoException e) {
                System.out.println(e.getMessage());
            }


        }
        return valor;

    }


}

