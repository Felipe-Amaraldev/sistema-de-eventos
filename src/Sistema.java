import java.util.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Sistema {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Evento> eventos = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void iniciar() {
        carregarEventos();

        int opcao;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Cadastrar evento");
            System.out.println("3 - Listar eventos");
            System.out.println("4 - Participar de evento");
            System.out.println("5 - Cancelar participação");
            System.out.println("6 - Eventos acontecendo agora");
            System.out.println("7 - Eventos passados");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarUsuario();
                    break;
                case 2:
                    cadastrarEvento();
                    break;
                case 3:
                    listarEventos();
                    break;
                case 4:
                    participarEvento();
                    break;
                case 5:
                    cancelarParticipacao();
                    break;
                case 6:
                    eventosAgora();
                    break;
                case 7:
                    eventosPassados();
                    break;
                case 0:
                    salvarEventos();
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // ================= USUÁRIO =================

    private void cadastrarUsuario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        usuarios.add(new Usuario(nome, endereco, idade, email));
        System.out.println("Usuário cadastrado!");
    }

    // ================= EVENTO =================

    private void cadastrarEvento() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.println("1-FESTA 2-ESPORTE 3-SHOW 4-TEATRO 5-ACADEMICO");
        int op = scanner.nextInt();
        scanner.nextLine();

        if (op < 1 || op > 5) {
            System.out.println("Categoria inválida!");
            return;
        }

        Categoria categoria = Categoria.values()[op - 1];

        LocalDateTime horario = lerDataHora();

        System.out.print("Descrição: ");
        String desc = scanner.nextLine();

        eventos.add(new Evento(nome, endereco, categoria, horario, desc));
        System.out.println("Evento cadastrado!");
    }

    private void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }

        Collections.sort(eventos, Comparator.comparing(Evento::getHorario));

        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i));
        }
    }

    // ================= PARTICIPAÇÃO =================

    private void participarEvento() {
        if (usuarios.isEmpty() || eventos.isEmpty()) {
            System.out.println("Cadastre usuários e eventos primeiro!");
            return;
        }

        System.out.println("Escolha o usuário:");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + " - " + usuarios.get(i));
        }
        int u = scanner.nextInt();

        System.out.println("Escolha o evento:");
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i));
        }
        int e = scanner.nextInt();
        scanner.nextLine();

        eventos.get(e).adicionarParticipante(usuarios.get(u));
        System.out.println("Participação confirmada!");
    }

    private void cancelarParticipacao() {
        System.out.println("Escolha o usuário:");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println(i + " - " + usuarios.get(i));
        }
        int u = scanner.nextInt();

        System.out.println("Escolha o evento:");
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + " - " + eventos.get(i));
        }
        int e = scanner.nextInt();
        scanner.nextLine();

        eventos.get(e).removerParticipante(usuarios.get(u));
        System.out.println("Participação cancelada!");
    }

    // ================= FILTROS =================

    private void eventosAgora() {
        for (Evento e : eventos) {
            if (e.estaAcontecendo()) {
                System.out.println(e);
            }
        }
    }

    private void eventosPassados() {
        for (Evento e : eventos) {
            if (e.jaOcorreu()) {
                System.out.println(e);
            }
        }
    }

    // ================= DATA (SIMPLES E CORRIGIDO) =================

    private LocalDateTime lerDataHora() {
        while (true) {
            try {
                System.out.print("Data (dd/MM/yyyy HH:mm): ");
                String data = scanner.nextLine();
                return LocalDateTime.parse(data, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato inválido! Ex: 19/08/2026 20:00");
            }
        }
    }

    // ================= ARQUIVO =================

    private void salvarEventos() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("eventos.txt"));

            for (Evento e : eventos) {
                bw.write(e.salvar());
                bw.newLine();
            }

            bw.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar.");
        }
    }

    private void carregarEventos() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("eventos.txt"));
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] p = linha.split(";");

                eventos.add(new Evento(
                        p[0],
                        p[1],
                        Categoria.valueOf(p[2]),
                        LocalDateTime.parse(p[3]),
                        p[4]
                ));
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Arquivo não encontrado.");
        }
    }
}