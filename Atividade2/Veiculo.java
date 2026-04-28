package Atividade2;

public abstract class Veiculo {
    private String marca;
    private String modelo;

    public Veiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void exibirDados() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo);
    }

    public abstract void acelerar();
}