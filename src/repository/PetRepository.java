package repository;

import enums.SexoPet;
import enums.TipoPet;
import model.Endereco;
import model.Pet;
import model.PetArquivo;
import util.ConstantUtils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PetRepository {

    public static void salvar(Pet pet) {
        Path arquivo = obterDiretorio(ConstantUtils.PATH_PETS_CADASTRADOS).resolve(gerarNomeArquivo(pet));
        try (BufferedWriter bw = Files.newBufferedWriter(arquivo)) {
            bw.write(pet.formatarParaArquivo());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void atualizar(PetArquivo petArquivo) {
        Path caminhoAntigo = petArquivo.getPathArquivo();
        String nomeArquivoAntigo = caminhoAntigo.getFileName().toString();
        String dateTimeRecortada = nomeArquivoAntigo.split("-")[0];

        String novoNomeArquivo = gerarNomeArquivo(petArquivo.getDadosPets(), dateTimeRecortada);

        if (nomeArquivoAntigo.equalsIgnoreCase(novoNomeArquivo)) {
            try (BufferedWriter bw = Files.newBufferedWriter(caminhoAntigo, StandardCharsets.UTF_8)) {
                bw.write(petArquivo.getDadosPets().formatarParaArquivo());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            Path caminhoNovo = obterDiretorio(ConstantUtils.PATH_PETS_CADASTRADOS).resolve(novoNomeArquivo);
            try {
                try (BufferedWriter bw = Files.newBufferedWriter(caminhoNovo, StandardCharsets.UTF_8)) {
                    bw.write(petArquivo.getDadosPets().formatarParaArquivo());
                }
                Files.deleteIfExists(caminhoAntigo);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    private static Path obterDiretorio(String path) {
        Path diretorio = Path.of(path);

        if (!Files.exists(diretorio) && !Files.isDirectory(diretorio)) {
            try {
                Files.createDirectories(diretorio);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return diretorio;
    }

    private static String gerarNomeArquivo(Pet dadosPet) {
        LocalDateTime now = LocalDateTime.now();
        String nowFormat = now.format(ConstantUtils.FORMATO_DATA_HORA_COMPACTO);

        String nomeCompletoFormat = dadosPet.getNomeCompleto().replaceAll("\\s+", "").toUpperCase();

        return nowFormat + "-" + nomeCompletoFormat + ".TXT";
    }
    private static String gerarNomeArquivo(Pet dadosPet,String dataFormatada ) {
        String nomeCompletoFormat = dadosPet.getNomeCompleto().replaceAll("\\s+", "").toUpperCase();
        return dataFormatada+ "-" + nomeCompletoFormat + ".TXT";
    }

    private static PetArquivo leituraArquivo(Path pathArquivoPet) {
        List<String> linhasArquivo;
        try {
            linhasArquivo = Files.readAllLines(pathArquivoPet, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        List<String> linhasFormatadas = new ArrayList<>();
        for (String linha : linhasArquivo) {
            linhasFormatadas.add(linha.replaceFirst(ConstantUtils.REGEX_PREFIXO_NUMERICO, ""));
        }

        if (linhasFormatadas.size() < 7) {
            throw new IllegalStateException(
                    "Arquivo de pet inválido ou incompleto (" + linhasFormatadas.size() + " linhas): " + pathArquivoPet.getFileName()
            );
        }

        String nome;
        String sobrenome;
        if (ConstantUtils.NAO_INFORMADO.equals(linhasFormatadas.get(0))) {
            nome = ConstantUtils.NAO_INFORMADO;
            sobrenome = "";
        } else {
            String[] nomeSeparados = linhasFormatadas.get(0).split("\\s+", 2);
            nome = nomeSeparados[0];
            sobrenome = nomeSeparados.length > 1 ? nomeSeparados[1] : "";
        }
        TipoPet tipoPet = TipoPet.buscarPorDescricao(linhasFormatadas.get(1));
        SexoPet sexoPet = SexoPet.buscarPorDescricao(linhasFormatadas.get(2));
        Endereco endereco = Endereco.separarEndereco(linhasFormatadas.get(3));


        Pet pet = new Pet(nome,
                sobrenome,
                tipoPet,
                sexoPet,
                endereco,
                linhasFormatadas.get(4),
                linhasFormatadas.get(5),
                linhasFormatadas.get(6));
        return new PetArquivo(pet, pathArquivoPet);
    }

    public static List<PetArquivo> listarTodos() {
        Path caminhoDaPasta = Path.of(ConstantUtils.PATH_PETS_CADASTRADOS);
        List<PetArquivo> pets = new ArrayList<>();
        if (!Files.isDirectory(caminhoDaPasta)) {
            return pets;
        }

        try (DirectoryStream<Path> arquivos = Files.newDirectoryStream(caminhoDaPasta, "*.{txt,TXT}")) {
            for (Path item : arquivos) {
                if (Files.isRegularFile(item)) {
                    pets.add(leituraArquivo(item));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao tentar ler a pasta: " + e.getMessage(),e);
        }

        return pets;
    }

    public static void deletar(PetArquivo pet) {
        Path caminhoArquivo = pet.getPathArquivo();

        try {
            Files.deleteIfExists(caminhoArquivo);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
