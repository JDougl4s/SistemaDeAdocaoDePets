package model;

import java.nio.file.Path;

public class PetArquivo {
    private Pet dadoPet;
    private Path pathArquivo;

    public PetArquivo(Pet dadoPet, Path pathArquivo) {
        this.dadoPet = dadoPet;
        this.pathArquivo = pathArquivo;
    }

    public Pet getDadosPets() {
        return dadoPet;
    }

    public void setDadosPets(Pet dadosPets) {
        this.dadoPet = dadosPets;
    }

    public Path getPathArquivo() {
        return pathArquivo;
    }

    public void setPathArquivo(Path pathArquivo) {
        this.pathArquivo = pathArquivo;
    }

}
