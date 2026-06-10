import java.util.Scanner;

public class SistemaMonitoramento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DadosMissao dados = new DadosMissao(5);
        SensorTemperatura tempSensor = new SensorTemperatura(1, "Sensor Central de Calor");
        SensorPressao pressaoSensor = new SensorPressao(2, "Sensor de Pressão Cabine");
        SensorRadiacao radSensor = new SensorRadiacao(3, "Sensor de Radiação Externa");

        PropulsaoQuimica motorQuimico = new PropulsaoQuimica(4, "Motor Principal", 15.5);
        PropulsaoEletrica motorEletrico = new PropulsaoEletrica(5, "Propulsor de Íons", 100.0);

        // Ligando sistemas básicos
        tempSensor.ligar();
        pressaoSensor.ligar();
        radSensor.ligar();
        motorQuimico.ligar();

        boolean rodando = true;

        while (rodando) {
            System.out.println("\n--- PLATAFORMA DE MONITORAMENTO ESPACIAL ---");
            System.out.println("1. Verificar Todos os Sensores");
            System.out.println("2. Controlar Propulsão");
            System.out.println("3. Atualizar Combustível");
            System.out.println("4. Sair");
            System.out.print("Escolha: ");

            int escolha = scanner.nextInt();

            switch (escolha) {
                case 1:
                    System.out.println("\n-- Lendo Sensores --");
                    double valorTemp = tempSensor.lerValor();
                    double valorPressao = pressaoSensor.lerValor();
                    double valorRad = radSensor.lerValor();

                    System.out.printf("Temperatura: %.2fC\n", valorTemp);
                    System.out.printf("Pressão: %.2f ATM\n", valorPressao);
                    System.out.printf("Radiação: %.2f mSv\n", valorRad);

                    // Alertas automáticos
                    if (valorTemp > 40) System.out.println("ALERTA CRÍTICO: Temperatura elevada!");
                    if (valorRad > 80) System.out.println("ALERTA CRÍTICO: Níveis de radiação perigosos!");
                    break;
                case 2:
                    System.out.print("Digite a potência de aceleração (0-100): ");
                    double pot = scanner.nextDouble();
                    System.out.println("Qual motor? (1 para Químico, 2 para Elétrico)");
                    int escolhaMotor = scanner.nextInt();
                    if (escolhaMotor == 1) motorQuimico.acelerar(pot);
                    else if (escolhaMotor == 2) motorEletrico.acelerar(pot);
                    else System.out.println("Motor inválido.");
                    break;
                case 3:
                    System.out.print("Informe o novo nível de combustível (%): ");
                    double comb = scanner.nextDouble();
                    dados.setCombustivel(comb);
                    break;
                case 4:
                    rodando = false;
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
}