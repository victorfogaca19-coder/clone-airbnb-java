import java.util.ArrayList;
import java.util.Date;

public class Cliente extends Usuario {

    private ArrayList<Reserva> reservas;

    public Cliente(String nome, String email, String senha) {
        super(nome, email, senha);
        reservas = new ArrayList<>();
    }

    public void realizarReserva(Propriedade p, Date checkIn, Date checkOut) {
        if(p.isDisponivel()) {
            Reserva r = new Reserva(p, this, checkIn, checkOut);
            reservas.add(r);
            p.setDisponivel(false);
            System.out.println("Sua reserva foi feita com sucesso!");
        } else {
            System.out.println("Propriedade não está disponivel :(");
        }
    }
    public void listarReservas() {
        for(Reserva r : reservas) {
            r.imprimirReserva();
        }
    }

    public void listarPropriedadesDisponiveis(ArrayList<Propriedade> lista) {
        for(Propriedade p : lista) {
            if(p.isDisponivel()) {
                p.imprimirDados();
            }
        }
    }
    @Override
    public void imprimirDados() {
        System.out.println("Cliente: " + nome + " - " + email);
    }
}
