package Atividade3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Alice", 8000));
        funcionarios.add(new Vendedor("Bruno", 4000));
        funcionarios.add(new Vendedor("Carla", 3500));

        for (Funcionario funcionario : funcionarios) {
            System.out.printf("Nome: %s - Salário: %.2f - Bônus: %.2f%n",
                    funcionario.getNome(),
                    funcionario.getSalario(),
                    funcionario.calcularBonus());
        }
    }
}
