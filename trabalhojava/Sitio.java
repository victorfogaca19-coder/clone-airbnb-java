public class Sitio extends Propriedade {

    private double areaTotal;

    public Sitio(String titulo, String desc, String loc, int cap, double preco,
                 Proprietario dono, double area) {
        super(titulo, desc, loc, cap, preco, dono);
        this.areaTotal = area;
    }

    @Override
    public void imprimirDados() {
        System.out.println("Sítio: " + titulo + " - Área: " + areaTotal + " m²");
    }

    @Override
    public double calcularPrecoTotal(int dias) {
        return precoPorNoite * dias;
    }
}
