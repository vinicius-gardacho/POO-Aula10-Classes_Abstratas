package Atividade2;

public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int numeroPortas) {
        super(marca, modelo);
        this.numeroPortas = numeroPortas;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    @Override
    public void acelerar() {
        System.out.println("O carro " + getMarca() + " " + getModelo() + " está acelerando!");
    }
}