import java.time.LocalDateTime;
import java.util.ArrayList;

public class Evento {

    private String nome;
    private String endereco;
    private Categoria categoria;
    private LocalDateTime horario;
    private String descricao;

    private ArrayList<Usuario> participantes = new ArrayList<>();

    public Evento(String nome, String endereco, Categoria categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void adicionarParticipante(Usuario u) {
        participantes.add(u);
    }

    public void removerParticipante(Usuario u) {
        participantes.remove(u);
    }

    public boolean estaAcontecendo() {
        LocalDateTime agora = LocalDateTime.now();
        return horario.isBefore(agora.plusHours(2)) && horario.isAfter(agora.minusHours(2));
    }

    public boolean jaOcorreu() {
        return horario.isBefore(LocalDateTime.now());
    }

    public String salvar() {
        return nome + ";" + endereco + ";" + categoria + ";" + horario + ";" + descricao;
    }

    @Override
    public String toString() {
        return nome + " | " + categoria + " | " + horario;
    }
}