public class SensorTemperatura extends ComponenteEspacial implements Sensor {

    public SensorTemperatura(int id, String nome) {
        super(id, nome);
    }

    @Override
    public void operar() {
        System.out.println("Monitorando a temperatura térmica...");
    }

    @Override
    public double lerValor() {
        return Math.random() * 50; // Simula a leitura do valor [cite: 75]
    }

    @Override
    public boolean verificarFuncionamento() {
        return status;
    }

    @Override
    public String retornarTipo() {
        return "Temperatura";
    }
}