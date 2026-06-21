import java.util.ArrayList;

class Proprietario extends Usuario {
    private ArrayList<Propriedade> propriedades = new ArrayList<>();

    public Proprietario(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public void cadastrarPropriedade(Propriedade p) {
        propriedades.add(p);
    }

    public ArrayList<Propriedade> getPropriedades() {
        return propriedades;
    }

    public void listarPropriedades() {
        if (propriedades.isEmpty()) {
            System.out.println("Não tem nenhuma propriedade cadastrada.");
            return;
        }
        for (Propriedade p : propriedades) {
            p.imprimirDados();
            System.out.println("---------------------------");
        }
    }

    public void listarPropriedadesAlugadas() {
        boolean achou = false;
        for (Propriedade p : propriedades) {
            if (!p.isDisponivel()) {
                p.imprimirDados();
                achou = true;
            }
        }
        if (!achou) System.out.println("Nenhuma propriedade alugada neste momento.");
    }

    @Override
    public void imprimirDados() {
        System.out.println("Proprietário: " + getNome() + " | Email: " + getEmail());
    }
}