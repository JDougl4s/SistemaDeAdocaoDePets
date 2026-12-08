package enums;

import util.StringUtils;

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

    @Override
    public String toString() {
        return this.descricao;
    }

    public static SexoPet buscarPorDescricao(String textoBusca) {
        String buscaFormatada = StringUtils.formatarParaBuscaEmMaiusculo(textoBusca);

        for (SexoPet opcao : SexoPet.values()) {
            String opcaoFormatada = StringUtils.formatarParaBuscaEmMaiusculo(opcao.getDescricao());
            if (opcaoFormatada.equals(buscaFormatada)) {
                return opcao;
            }
        }
        return null;
    }
}

