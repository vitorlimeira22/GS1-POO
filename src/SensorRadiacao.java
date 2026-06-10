public class SensorRadiacao extends ComponenteEspacial implements Sensor {

    public SensorRadiacao(int id, String nome) {
        super(id, nome);
    }

    @Override
    public void operar() {
        System.out.println("Monitorando níveis de radiação cósmica...");
    }

    @Override
    public double lerValor() {
        return Math.random() * 100; // Simula leitura de radiação
    }

    @Override
    public boolean verificarFuncionamento() {
        return status;
    }

    @Override
    public String retornarTipo() {
        return "Radiação";
    }
}