public class PropulsaoEletrica extends SistemaPropulsao {
    private double nivelBateria; // Atributo específico desta classe

    public PropulsaoEletrica(int id, String nome, double nivelBateria) {
        super(id, nome);
        this.nivelBateria = nivelBateria;
    }

    @Override
    public void operar() {
        System.out.println("Motor elétrico de íons em operação.");
    }

    @Override
    public void acelerar(double porcentagem) {
        if (porcentagem >= 0 && porcentagem <= 100) {
            this.potenciaAtual = porcentagem;
            System.out.println("Acelerando motor elétrico para " + porcentagem + "%. Operação silenciosa.");
        } else {
            System.out.println("Erro: Potência deve ser entre 0 e 100.");
        }
    }
}