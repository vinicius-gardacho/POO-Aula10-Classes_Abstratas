package Atividade1;

public class Main{
    public static void main(String[] args){
        Cachorro c1 = new Cachorro("Rex", 5);
        Cachorro c2 = new Cachorro("Bolt", 2);
        Cachorro c3 = new Cachorro("Toby", 4);
        Gato g1 = new Gato("Mia", 3);
        Gato g2 = new Gato("Luna", 1);
        Gato g3 = new Gato("Simba", 2);

        System.out.println("Cachorros:");
        System.out.println(c1.getNome() + " - Idade: " + c1.getIdade());
        c1.emitirSom();
        System.out.println(c2.getNome() + " - Idade: " + c2.getIdade());
        c2.emitirSom();
        System.out.println(c3.getNome() + " - Idade: " + c3.getIdade());
        c3.emitirSom();

        System.out.println("Gatos:");
        System.out.println(g1.getNome() + " - Idade: " + g1.getIdade());
        g1.emitirSom();
        System.out.println(g2.getNome() + " - Idade: " + g2.getIdade());
        g2.emitirSom();
        System.out.println(g3.getNome() + " - Idade: " + g3.getIdade());
        g3.emitirSom();


        
    }
}