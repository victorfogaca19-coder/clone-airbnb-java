import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {

    static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    static ArrayList<Propriedade> listaPropriedades = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Proprietario p1 = new Proprietario("João", "j@j.com", "123");
        Cliente c1 = new Cliente("Maria", "m@m.com", "abc");

        listaUsuarios.add(p1);
        listaUsuarios.add(c1);

        Casa casa = new Casa("Casa da Praia", "Frente ao mar", "Santos",
        6, 300, p1, true, 2);

        listaPropriedades.add(casa);
        p1.cadastrarPropriedade(casa);

        int opcao = 0;

        while(opcao != 3) {
            System.out.println("1 - Proprietário");
            System.out.println("2 - Cliente");
            System.out.println("3 - Sair");
            opcao = sc.nextInt();

            if(opcao == 1) {
                System.out.println("PROPRIETÁRIO");
                p1.listarPropriedades();
            }

            if(opcao == 2) {
                System.out.println("CLIENTE");
                c1.listarPropriedadesDisponiveis(listaPropriedades);
         }
     }

        sc.close();
  }
}
