public abstract class SistemaPropulsao extends ComponenteEspacial {
    protected double potenciaAtual;

    public SistemaPropulsao(int id, String nome) {
        super(id, nome);
        this.potenciaAtual = 0;
    }

    // Sobrescrever o método acelerar para cada tipo de propulsão [cite: 54]
    public abstract void acelerar(double porcentagem);
}