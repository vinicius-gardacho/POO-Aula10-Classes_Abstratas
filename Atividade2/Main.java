package Atividade2;

public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 4);
        Moto moto = new Moto("Honda", "CB500", 500);

        System.out.println("Dados do carro:");
        carro.exibirDados();
        System.out.println("Portas: " + carro.getNumeroPortas());
        carro.acelerar();

        System.out.println();
        System.out.println("Dados da moto:");
        moto.exibirDados();
        System.out.println("Cilindradas: " + moto.getCilindradas());
        moto.acelerar();
    }
}