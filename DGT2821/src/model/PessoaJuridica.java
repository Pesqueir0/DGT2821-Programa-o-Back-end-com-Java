package model;

public class PessoaJuridica extends Pessoa {
    private String cnpj;

    public PessoaJuridica(int id, String nome, String cnpj) {
        super(id, nome);
        this.cnpj = cnpj;
    }

    @Override
    public void exibir() {
        System.out.println("Id: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("CNPJ: " + cnpj);
    }
}