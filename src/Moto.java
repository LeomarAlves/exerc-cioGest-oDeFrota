public final class Moto extends Veiculo{
    public Moto(String placa, String modelo, double capacidade, double consumo) {
        super(placa, modelo, capacidade, consumo);
    }

    @Override
    public double calcularCustoViagem(double distancia, double precoCombustivel) {
        double custoCombustivel = (distancia / getConsumoKmL()) * precoCombustivel;

        return custoCombustivel;
    }

}
