package enums;

import util.StringUtils;

public enum TipoPet {
    CACHORRO(1,"Cachorro"),
    GATO(2,"Gato");

    private final int codigo;
    private final String descricao;

    TipoPet(int codigo, String descricao) {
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

    public static TipoPet buscarPorDescricao(String textoBusca) {
        String buscaFormatada = StringUtils.formatarParaBuscaEmMaiusculo(textoBusca);

        for (TipoPet opcao : TipoPet.values()) {
            String opcaoFormatada = StringUtils.formatarParaBuscaEmMaiusculo(opcao.getDescricao());
            if (opcaoFormatada.equals(buscaFormatada)) {
                return opcao;
            }
        }
        return null;
    }
}
