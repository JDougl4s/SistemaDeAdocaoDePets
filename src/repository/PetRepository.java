package repository;

import model.Pet;
import util.ConstantUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PetRepository {

    public static void salvar(Pet pet) {

    }

    private static Path obterDiretorio()  {
        Path diretorio = Path.of(ConstantUtils.PATH_PETS_CADASTRADOS);

        if (!Files.exists(diretorio) && !Files.isDirectory(diretorio)) {
            try {
                Files.createDirectories(diretorio);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return diretorio;
    }
}
