package repository;

import model.Pet;
import util.ConstantUtils;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class PetRepository {

    public static void salvar(Pet pet) {
        Path arquivo = obterDiretorio(ConstantUtils.PATH_PETS_CADASTRADOS).resolve(gerarNomeArquivo(pet));
        try(BufferedWriter bw = Files.newBufferedWriter(arquivo)){
            bw.write(pet.formatarParaArquivo());
        } catch (IOException e) {
            throw new RuntimeException(e);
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
}
