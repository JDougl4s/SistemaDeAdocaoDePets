package service;

import enums.SexoPet;
import enums.TipoPet;
import exceptions.DadosInvalidoException;
import exceptions.OpcaoInvalidaException;
import model.Endereco;
import model.Pet;
import model.PetArquivo;
import repository.GerenciadorFormulario;
import repository.PetRepository;
import util.ConstantUtils;
import util.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PetService {

    public static void cadastrarPet(Scanner sc) {
        List<String> perguntas = GerenciadorFormulario.leitorFormulario();

        String nome = null;
        String sobrenome = null;
        TipoPet tipoPet = null;
        SexoPet sexoPet = null;
        Endereco endereco = null;
        String idade = null;
        String peso = null;
        String raca = null;

        for (int i = 0; i < perguntas.size(); i++) {
            try {
                switch (i) {
                    case 0:
                        System.out.println(perguntas.get(i));
                        String[] nomeCompleto = PetValidator.validarNomeSobrenome(sc.nextLine());
                        nome = nomeCompleto[0];
                        sobrenome = nomeCompleto[1];
                        break;
                    case 1:
                        System.out.println(perguntas.get(i));
                        tipoPet = PetValidator.validarTipoPet(sc.nextLine());
                        break;
                    case 2:
                        System.out.println(perguntas.get(i));
                        sexoPet = PetValidator.validarSexoPet(sc.nextLine());
                        break;
                    case 3:
                        System.out.println(perguntas.get(i));
                        System.out.print("Qual a rua: ");
                        String rua = sc.nextLine();
                        System.out.print("Qual o número: ");
                        String numero = sc.nextLine();
                        System.out.print("Qual a cidade: ");
                        String cidade = sc.nextLine();
                        endereco = PetValidator.validarEndereco(rua, numero, cidade);
                        break;
                    case 4:
                        System.out.println(perguntas.get(i));
                        idade = PetValidator.validarIdade(sc.nextLine());
                        break;
                    case 5:
                        System.out.println(perguntas.get(i));
                        peso = PetValidator.validarPeso(sc.nextLine());
                        break;
                    case 6:
                        System.out.println(perguntas.get(i));
                        raca = PetValidator.validarRaca(sc.nextLine());
                        break;
                }
            } catch (DadosInvalidoException e) {
                System.out.println(e.getMessage());
                i--;
            }
        }

        Pet pet = new Pet(nome, sobrenome, tipoPet, sexoPet, endereco, idade, peso, raca);

        PetRepository.salvar(pet);
        System.out.println("Pet cadastrado com sucesso!");
    }

    public static void listarPets() {
        List<PetArquivo> pets = PetRepository.listarTodos();

        if (pets.isEmpty()) {
            System.out.println("Nenhum pet cadastrado ainda. Utilize a opção 1 do menu para cadastrar o primeiro.");
            return;
        }
        for (int i = 0; i < pets.size(); i++) {
            PetArquivo pet = pets.get(i);
            System.out.println(i + 1 + ". " + pet.getDadosPets().toString());

        }
    }

    public static void buscarPorCriterio(Scanner sc) {
        List<PetArquivo> petsCadastrados = PetRepository.listarTodos();
        if (petsCadastrados.isEmpty()) {
            System.out.println("Nenhum pet cadastrado ainda. Utilize a opção 1 do menu para cadastrar o primeiro.");
            return;
        }
        List<PetArquivo> petsEncontrados = filtrarPets(petsCadastrados, MenuService.menuCriterios(sc));

        if (petsEncontrados.isEmpty()) {
            System.out.println("Nenhum pet encontrado com os critérios informados.");
        } else {
            System.out.println("========== PETS ENCONTRADOS ==========");
            for (int i = 0; i < petsEncontrados.size(); i++) {
                System.out.println(i + 1 + ". " + petsEncontrados.get(i).getDadosPets().toString());
            }
        }
    }

    public static List<PetArquivo> filtrarPets(List<PetArquivo> petsCadastrados,
                                               Map<Integer, String> filtros) {
        List<PetArquivo> petsEncontrados = new ArrayList<>();

        for (PetArquivo pet : petsCadastrados) {

            boolean atendeTodosFiltros = true;
            for (int criterio : filtros.keySet()) {
                String valorFiltro = filtros.get(criterio);
                switch (criterio) {
                    case 0:
                        String tipoPet = pet.getDadosPets().getTipoPet().toString();
                        atendeTodosFiltros = verificarCriterio(criterio, valorFiltro, tipoPet);
                        break;

                    case 1:
                        String nomeCompleto = pet.getDadosPets().getNomeCompleto();
                        atendeTodosFiltros = verificarCriterio(criterio, valorFiltro, nomeCompleto);
                        break;
                    case 2:
                        String sexoPet = pet.getDadosPets().getSexoPet().toString();
                        atendeTodosFiltros = verificarCriterio(criterio, valorFiltro, sexoPet);
                        break;

                    case 3:
                        String idadePet = pet.getDadosPets().getIdade();
                        atendeTodosFiltros = verificarCriterio(criterio, valorFiltro, idadePet);
                        break;

                    case 4:
                        String pesoPet = pet.getDadosPets().getPeso();
                        atendeTodosFiltros = verificarCriterio(criterio, valorFiltro, pesoPet);
                        break;

                    case 5:
                        String racaPet = pet.getDadosPets().getRaca();
                        atendeTodosFiltros = verificarCriterio(criterio, valorFiltro, racaPet);
                        break;
                    case 6:
                        String ruaPet = pet.getDadosPets().getEndereco().getRua();
                        String numeroPet = pet.getDadosPets().getEndereco().getNumeroCasa();
                        String cidadePet = pet.getDadosPets().getEndereco().getCidade();

                        boolean atendeCriterioEndereco = verificarCriterio(criterio, valorFiltro, ruaPet)
                                || (!verificarConstante(numeroPet) && verificarCriterio(criterio, valorFiltro, numeroPet))
                                || verificarCriterio(criterio, valorFiltro, cidadePet);

                        if (!atendeCriterioEndereco) {
                            atendeTodosFiltros = false;
                        }
                        break;

                }
                if (!atendeTodosFiltros) {
                    break;
                }
            }
            if (atendeTodosFiltros) {
                petsEncontrados.add(pet);
            }
        }
        return petsEncontrados;
    }


    private static String normalizarTexto(String texto) {
        if (texto == null) {
            return "";
        }
        return Utils.formatarAcentos(texto.trim().toLowerCase());
    }

    private static boolean verificarConstante(String campo) {
        return ConstantUtils.NAO_INFORMADO.equals(campo);
    }

    private static boolean verificarCriterio(int opcao, String valorFiltro, String campo) {
        String filtroNormalizado = normalizarTexto(valorFiltro);
        if (opcao == 0 || opcao == 2 || opcao == 3 || opcao == 4) {
            return normalizarTexto(campo).equals(filtroNormalizado);
        } else if (opcao == 1 || opcao == 5) {
            return !verificarConstante(campo) && normalizarTexto(campo).contains(filtroNormalizado);
        } else if (opcao == 6) {
            return normalizarTexto(campo).contains(filtroNormalizado);
        }
        return true;
    }

    public static void alterarPet(Scanner sc) {
        List<PetArquivo> petsCadastrados = PetRepository.listarTodos();
        if (petsCadastrados.isEmpty()) {
            System.out.println("Nenhum pet cadastrado ainda. Utilize a opção 1 do menu para cadastrar o primeiro.");
            return;
        }
        List<PetArquivo> petsEncontrados = filtrarPets(petsCadastrados, MenuService.menuCriterios(sc));

        if (petsEncontrados.isEmpty()) {
            System.out.println("Nenhum pet encontrado com os critérios informados.");
            return;
        } else {
            System.out.println("========== PETS ENCONTRADOS ==========");
            for (int i = 0; i < petsEncontrados.size(); i++) {
                System.out.println(i + 1 + ". " + petsEncontrados.get(i).getDadosPets().toString());
            }
        }

        PetArquivo pet;
        String nomeAntigo;
        while (true) {
            System.out.println("=======================================");
            System.out.println("--> Escolha pelo índice - índice 0 retornar ao menu <--");
            System.out.print("Qual pet deseja alterar: ");

            try {
                int opcao1 = Integer.parseInt(sc.nextLine().trim());
                if (opcao1 > petsEncontrados.size() || opcao1 < 0) {
                    throw new OpcaoInvalidaException("Erro: O pet escolhido nao foi listado");
                }
                if (opcao1 == 0) {
                    return;
                }
                pet = petsEncontrados.get(opcao1 - 1);
                nomeAntigo = petsEncontrados.get(opcao1 - 1).getDadosPets().getNomeCompleto();
                break;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada inválida! Digite apenas números.");
            } catch (OpcaoInvalidaException e) {
                System.out.println(e.getMessage());
            }

        }

        System.out.println("=================== PET ESCOLHIDO ===================");
        System.out.println(pet.getDadosPets().toString());

        int opcao2;
        boolean loop = true;
        while (loop) {
            System.out.println("================ DADOS PARA ALTERAR =================");
            System.out.println("1 - Nome ou Sobrenome");
            System.out.println("2 - Idade");
            System.out.println("3 - Peso");
            System.out.println("4 - Raça");
            System.out.println("5 - Endereço");
            System.out.println("6 - Concluir alterações");
            System.out.println("0 - Cancelar");
            System.out.print("Escolha um desses critérios: ");
            opcao2 = Utils.verificarOpcao(sc.nextLine(), 0, 6);

            try {
                switch (opcao2) {
                    case 1:
                        System.out.print("Faca sua alteração: ");
                        String[] nomeCompleto = PetValidator.validarNomeSobrenome(sc.nextLine());
                        pet.getDadosPets().setNome(nomeCompleto[0]);
                        pet.getDadosPets().setSobrenome(nomeCompleto[1]);
                        break;
                    case 2:
                        System.out.print("Faca sua alteração: ");
                        pet.getDadosPets().setIdade(PetValidator.validarIdade(sc.nextLine()));
                        break;
                    case 3:
                        System.out.print("Faca sua alteração: ");
                        pet.getDadosPets().setPeso(PetValidator.validarPeso(sc.nextLine()));
                        break;
                    case 4:
                        System.out.print("Faca sua alteração: ");
                        pet.getDadosPets().setRaca(PetValidator.validarRaca(sc.nextLine()));
                        break;
                    case 5:
                        System.out.print("Qual a rua: ");
                        String rua = sc.nextLine();
                        System.out.print("Qual o número: ");
                        String numero = sc.nextLine();
                        System.out.print("Qual a cidade: ");
                        String cidade = sc.nextLine();
                        pet.getDadosPets().setEndereco(PetValidator.validarEndereco(rua, numero, cidade));
                        break;
                    case 6:
                        System.out.println("Nome antigo: "+ nomeAntigo+" - Nome Atual: "+pet.getDadosPets().getNomeCompleto());
                        System.out.println("Alterações concluídas.");
                        loop = false;
                        break;
                    case 0:
                        return;
                }
            } catch (DadosInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
        PetRepository.atualizar(pet);
    }

    public static void deletarPet(Scanner sc) {List<PetArquivo> petsCadastrados = PetRepository.listarTodos();
        if (petsCadastrados.isEmpty()) {
            System.out.println("Nenhum pet cadastrado ainda. Utilize a opção 1 do menu para cadastrar o primeiro.");
            return;
        }
        List<PetArquivo> petsEncontrados = filtrarPets(petsCadastrados, MenuService.menuCriterios(sc));

        if (petsEncontrados.isEmpty()) {
            System.out.println("Nenhum pet encontrado com os critérios informados.");
            return;
        } else {
            System.out.println("========== PETS ENCONTRADOS ==========");
            for (int i = 0; i < petsEncontrados.size(); i++) {
                System.out.println(i + 1 + ". " + petsEncontrados.get(i).getDadosPets().toString());
            }
        }

        PetArquivo pet;
        while (true) {
            System.out.println("=======================================");
            System.out.println("--> Escolha pelo índice - índice 0 retornar ao menu <--");
            System.out.print("Qual pet deseja excluir: ");

            try {
                int opcao1 = Integer.parseInt(sc.nextLine().trim());
                if (opcao1 > petsEncontrados.size() || opcao1 < 0) {
                    throw new OpcaoInvalidaException("Erro: O pet escolhido nao foi listado");
                }
                if (opcao1 == 0) {
                    return;
                }
                pet = petsEncontrados.get(opcao1 - 1);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada inválida! Digite apenas números.");
            } catch (OpcaoInvalidaException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("=================== PET ESCOLHIDO ===================");
        System.out.println(pet.getDadosPets().toString());

        while (true) {
            try {
                System.out.print("Tem certeza que deseja excluir? (Sim/Não): ");
                String opcao = sc.nextLine().trim();

                if (opcao.equalsIgnoreCase("SIM")) {
                    PetRepository.deletar(pet);
                    System.out.println("Pet excluído com sucesso.");
                    break;
                } else if (opcao.equalsIgnoreCase("NÃO") || opcao.equalsIgnoreCase("NAO")) {
                    System.out.println("Exclusão cancelada.");
                    break;
                } else {
                    throw new OpcaoInvalidaException("Erro: Opção incorreta, escolha Sim ou Não.");
                }
            } catch (OpcaoInvalidaException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}