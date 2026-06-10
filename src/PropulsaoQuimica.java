public class PropulsaoQuimica extends SistemaPropulsao {
    private double taxaConsumo; // Atributo específico [cite: 53]

    public PropulsaoQuimica(int id, String nome, double taxaConsumo) {
        super(id, nome); // [cite: 55]
        this.taxaConsumo = taxaConsumo;
    }

    @Override
    public void operar() {
        System.out.println("Motor químico em operação.");
    }

    @Override
    public void acelerar(double porcentagem) {
        if (porcentagem >= 0 && porcentagem <= 100) { // [cite: 83]
            this.potenciaAtual = porcentagem;
            System.out.println("Acelerando motor químico para " + porcentagem + "%."); // [cite: 81]
        } else {
            System.out.println("Erro: Potência deve ser entre 0 e 100."); // [cite: 83]
        }
    }
}