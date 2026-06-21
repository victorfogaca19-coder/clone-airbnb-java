public abstract class Usuario {
    protected String nome;
    protected String email;
    protected String senha;

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }

    public void setNome(String n){ nome = n; }
    public void setEmail(String e){ email = e; }
    public void setSenha(String s){ senha = s; }

    public abstract void imprimirDados();
}
