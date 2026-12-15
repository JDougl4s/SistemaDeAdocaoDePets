package model;

import enums.SexoPet;
import enums.TipoPet;

public class Pet {
    private String nome;
    private String sobrenome;
    private TipoPet tipoPet;
    private SexoPet sexoPet;
    private Endereco endereco;
    private String idade;
    private String peso;
    private String raca;

    public Pet(String nome, String sobrenome, TipoPet tipoPet, SexoPet sexoPet, Endereco endereco, String idade, String peso, String raca) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.tipoPet = tipoPet;
        this.sexoPet = sexoPet;
        this.endereco = endereco;
        this.idade = idade;
        this.peso = peso;
        this.raca = raca;
    }

    @Override
    public String toString() {
        return getNomeCompleto()+" - "+tipoPet.getDescricao()+" - "+sexoPet.getDescricao()+" - "
                +endereco.juncaoEndereco()+" - "+getIdade()+" - "+getPeso()+" - "+getRaca();
    }

    public String formatarParaArquivo(){
        return String.join(System.lineSeparator(),
                "1 - "+getNomeCompleto(),
                "2 - "+tipoPet.getDescricao(),
                "3 - "+sexoPet.getDescricao(),
                "4 - "+endereco.juncaoEndereco(),
                "5 - "+getIdade(),
                "6 - "+getPeso(),
                "7 - "+getRaca());
    }

    public String getNomeCompleto() {
        if (sobrenome == null || sobrenome.isBlank()) {
            return nome;
        }
        return nome + " " + sobrenome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public TipoPet getTipoPet() {
        return tipoPet;
    }

    public void setTipoPet(TipoPet tipoPet) {
        this.tipoPet = tipoPet;
    }

    public SexoPet getSexoPet() {
        return sexoPet;
    }

    public void setSexoPet(SexoPet sexoPet) {
        this.sexoPet = sexoPet;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getPeso() {
        return peso;
    }

    public void setPeso(String peso) {
        this.peso = peso;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}
