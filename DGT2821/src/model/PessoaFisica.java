package model;

public class PessoaFisica extends Pessoa {
    private String cpf;

    public PessoaFisica(int id, String nome, String cpf) {
        super(id, nome);
        this.cpf = cpf;
    }

    @Override
    public void exibir() {
        System.out.println("ID: " + id + " | Nome: " + nome + " | CPF: " + cpf);
    }
}