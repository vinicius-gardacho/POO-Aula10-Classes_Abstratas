package Atividade1;

abstract class Animal{
    private String nome;
    private int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    abstract void emitirSom();

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}