public abstract class Veiculo {
    private final String placa;
    private String modelo;
    private double capacidadeCarga;
    private double consumoKmL;
    private static int totalVeiculos = 0;

    public Veiculo(String placa, String modelo, double capacidade, double consumo) {
        this.placa = placa;
        this.modelo = modelo;
        setCapacidadeCarga(capacidade);
        this.consumoKmL = consumo;
        totalVeiculos++;
    }

    public String getPlaca() { return placa;}
    public static int getTotalVeiculos() {return totalVeiculos;};

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public double getConsumoKmL() {
        return consumoKmL;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        if (capacidadeCarga > 0) {
            this.capacidadeCarga = capacidadeCarga;
        } else {
            System.out.println("Erro: a capacidade deve ser positiva!");
        }
    }

    public abstract double calcularCustoViagem(double distancia, double precoCombustivel);

}
