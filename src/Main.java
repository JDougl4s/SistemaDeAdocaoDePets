
import exceptions.OpcaoInvalidaException;
import service.PetService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean loop01 = true;

        while (loop01) {
            System.out.println("================== MENU DO SISTEMA ==================");
            System.out.println("1. Cadastrar um novo pet");
            System.out.println("2. Alterar os dados do pet cadastrado");
            System.out.println("3. Deletar um pet cadastrado");
            System.out.println("4. Listar todos os pets cadastrados");
            System.out.println("5. Listar pets por algum critério (idade, nome, raça)");
            System.out.println("6. Sair");
            System.out.println("=====================================================");


            System.out.print("Escolha uma opção: ");
            int opcao = 0;
            try {
                opcao = Integer.parseInt(sc.nextLine());

                if (opcao <= 0 || opcao > 6) {
                    throw new OpcaoInvalidaException("Erro: Digite apenas opções de 1 a 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Entrada inválida! Digite apenas números.");
            } catch (OpcaoInvalidaException e) {
                System.out.println(e.getMessage());
            }

            switch (opcao) {
                case 6:
                    loop01 = false;
                    System.out.println("Encerrando sistema...");
                    break;
                case 1:
                    PetService.cadastrarPet(sc);
                    break;
                case 2:
                    PetService.alterarPet(sc);
                    break;
                case 3:
                    PetService.deletarPet(sc);
                    break;
                case 4:
                    PetService.listarPets();
                    break;
                case 5:
                    PetService.buscarPorCriterio(sc);
                    break;

            }
        }
        sc.close();

    }
}
