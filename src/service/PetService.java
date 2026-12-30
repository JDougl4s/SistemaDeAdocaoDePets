package service;

import enums.SexoPet;
import enums.TipoPet;
import exceptions.DadosInvalidoException;
import model.Endereco;
import model.Pet;
import model.PetArquivo;
import repository.GerenciadorFormulario;
import repository.PetRepository;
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

        if (pets.isEmpty()){
            System.out.println("Nenhum pet cadastrado ainda. Utilize a opção 1 do menu para cadastrar o primeiro.");
            return;
        }
        for (int i = 0; i < pets.size(); i++) {
            PetArquivo pet = pets.get(i);
            System.out.println(i+1+". "+pet.getDadosPets().toString());

        }
    }

    public static void buscarPorCriterio(Scanner sc){
        List<PetArquivo> pets = PetRepository.listarTodos();
        if (pets.isEmpty()){
            System.out.println("Nenhum pet cadastrado ainda. Utilize a opção 1 do menu para cadastrar o primeiro.");
            return;
        }
        Map<Integer, String> filtros = MenuService.menuCriterios(sc);

    }
}