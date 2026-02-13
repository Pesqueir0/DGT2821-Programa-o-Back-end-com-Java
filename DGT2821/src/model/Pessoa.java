package model;
import java.io.Serializable;

public abstract class Pessoa implements Serializable {
    protected int id;
    protected String nome;

    public Pessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Essencial para busca e exclusão
    public int getId() {
        return id;
    }

    // Essencial para a funcionalidade de Alterar (Opção 2)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract void exibir();
}