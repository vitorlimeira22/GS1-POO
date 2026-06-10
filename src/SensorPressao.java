public class SensorPressao extends ComponenteEspacial implements Sensor {

    public SensorPressao(int id, String nome) {
        super(id, nome);
    }

    @Override
    public void operar() {
        System.out.println("Monitorando a pressão interna...");
    }

    @Override
    public double lerValor() {
        return Math.random() * 15; // Simula leitura em PSI ou ATM
    }

    @Override
    public boolean verificarFuncionamento() {
        return status;
    }

    @Override
    public String retornarTipo() {
        return "Pressão";
    }
}