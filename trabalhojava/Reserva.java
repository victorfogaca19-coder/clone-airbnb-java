import java.util.Date;

public class Reserva {

    private Propriedade propriedade;
    private Cliente cliente;
    private Date checkIn;
    private Date checkOut;
    private double custoTotal;

    public Reserva(Propriedade p, Cliente c, Date in, Date out) {
        this.propriedade = p;
        this.cliente = c;
        this.checkIn = in;
        this.checkOut = out;
        int dias = (int)((out.getTime() - in.getTime()) / (1000*60*60*24));
        this.custoTotal = p.calcularPrecoTotal(dias);
    }

    public void imprimirReserva() {
        System.out.println("Reserva de " + cliente.getNome() +
                           " na propriedade " + propriedade.titulo +
                           " - Total: R$ " + custoTotal);
    }
}
