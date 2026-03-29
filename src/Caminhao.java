public class Caminhao extends Veiculo{

    public Caminhao(String placa, String modelo, double capacidade, double consumo) {
        super(placa, modelo, capacidade, consumo);
    }

    @Override
    public double calcularCustoViagem(double distancia, double precoCombustivel) {
        double custoCombustivel = (distancia / getConsumoKmL()) * precoCombustivel;
        double taxaCarga = 0.10 * distancia * getCapacidadeCarga();

        return custoCombustivel + taxaCarga;
    }
}
