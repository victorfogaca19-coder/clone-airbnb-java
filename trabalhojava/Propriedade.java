public abstract class Propriedade {

    protected String titulo;
    protected String descricao;
    protected String localizacao;
    protected int capacidade;
    protected double precoPorNoite;
    protected Proprietario dono;
    protected boolean disponivel;

    public Propriedade(String titulo, String descricao, String localizacao,
                       int capacidade, double precoPorNoite, Proprietario dono) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.capacidade = capacidade;
        this.precoPorNoite = precoPorNoite;
        this.dono = dono;
        this.disponivel = true; 
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean d) {
        this.disponivel = d;
    }

    public String getTitulo() {
        return titulo;
    }

    public Proprietario getDono() {
        return dono;
    }

    public abstract void imprimirDados();
    public abstract double calcularPrecoTotal(int dias);
}
