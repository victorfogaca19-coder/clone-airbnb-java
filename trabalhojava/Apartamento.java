public class Apartamento extends Propriedade {

    private int andar;
    private double taxa;

    public Apartamento(String titulo, String desc, String loc, int cap, double preco,
                       Proprietario dono, int andar, double taxa) {
        super(titulo, desc, loc, cap, preco, dono);
        this.andar = andar;
        this.taxa = taxa;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Apto: " + titulo + " - Andar: " + andar +
                           " - Local: " + localizacao);
    }

    @Override
    public double calcularPrecoTotal(int dias) {
        return taxa + (precoPorNoite * dias);
    }
}
