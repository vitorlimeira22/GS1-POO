public abstract class ComponenteEspacial {
    protected int id;
    protected String nome;
    protected boolean status;
    protected double temperatura;

    public ComponenteEspacial(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.status = false;
        this.temperatura = 20.0;
    }

    public void ligar() { this.status = true; }
    public void desligar() { this.status = false; }

  
    public abstract void operar();
}