package enums;

public enum SexoPet {
    MACHO(1,"Macho"),
    FEMEA(2,"Fêmea");

    private final int codigo;
    private final String descricao;

    SexoPet(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }
}

