public class DadosMissao {
    private String coordenadas; // [cite: 40]
    private double combustivel; // [cite: 87]
    private int tripulantes; // [cite: 90]
    private final String SENHA_ACESSO = "ALPHA2026";

    public DadosMissao(int tripulantes) {
        this.tripulantes = tripulantes;
        this.combustivel = 100.0;
    }

    public void setCombustivel(double combustivel) {
        if (combustivel >= 0 && combustivel <= 100) { // Validação [cite: 43]
            this.combustivel = combustivel;
            if (this.combustivel < 20) {
                System.out.println("ALERTA: Combustível inferior a 20%!"); // [cite: 88]
            }
        } else {
            System.out.println("Erro: O combustível deve estar entre 0 e 100.");
        }
    }

    public double getCombustivel() {
        return combustivel;
    }

    public String getCoordenadas(String senhaFornecida) {
        if (this.SENHA_ACESSO.equals(senhaFornecida)) { // Protegido por senha [cite: 42, 86]
            return this.coordenadas;
        } else {
            return "Acesso Recusado: Senha incorreta.";
        }
    }
}