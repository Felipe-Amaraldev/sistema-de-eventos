public class Usuario {

    private String nome;
    private String endereco;
    private int idade;
    private String email;

    public Usuario(String nome, String endereco, int idade, String email) {
        this.nome = nome;
        this.endereco = endereco;
        this.idade = idade;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return nome + " | " + idade + " anos | " + email;
    }
}