public class Casa extends Propriedade {

    private boolean temPiscina;
    private int numeroQuartos;

    public Casa(String titulo, String descricao, String localizacao,
                int capacidade, double precoPorNoite, Proprietario dono,
                boolean temPiscina, int numeroQuartos) {

        super(titulo, descricao, localizacao, capacidade, precoPorNoite, dono);
        this.temPiscina = temPiscina;
        this.numeroQuartos = numeroQuartos;
 }

    @Override
    public void imprimirDados() {
        System.out.println("Casa: " + titulo +
                " | Local: " + localizacao +
                " | Quartos: " + numeroQuartos +
                " | Piscina: " + (temPiscina ? "Sim" : "Não") +
                " | Preço/noite: R$ " + precoPorNoite);
  }

    @Override
    public double calcularPrecoTotal(int dias) {
        return precoPorNoite * dias;
     }
}
