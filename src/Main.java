import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Veiculo> frota = new ArrayList<>();

        frota.add(new Caminhao("ABC-1234", "Volvo FH", 20.0, 3.5));
        frota.add(new Moto("XYZ-5678", "Honda CB 500", 0.2, 22.0));
        frota.add(new Caminhao("DEF-5678", "Scania R500", 30.0, 2.8));

        double precoDiesel = 6.50;
        double distancia = 500.0;

        System.out.println("--- Relatório de Custos da Viagem ---");

        for (Veiculo v : frota) {
            double custo = v.calcularCustoViagem(distancia, precoDiesel);
            System.out.printf("Veículo %s - custo R$ %.2f %n", v.getPlaca(), custo);
        }

        System.out.println("Total de veículos na frota: " + Veiculo.getTotalVeiculos());
    }
}