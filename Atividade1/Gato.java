package Atividade1;

class Gato extends Animal{
    public Gato(String nome, int idade){
        super(nome, idade);
    }
    @Override
    void emitirSom(){
        System.out.println("Miau Miau");
    }
}