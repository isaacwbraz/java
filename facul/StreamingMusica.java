package facul;

import java.util.ArrayList;
import java.util.Scanner;

class Musica {
    private String titulo;
    private String artista;
    private int duracao; // em segundos
    private String genero;

    public Musica(String titulo, String artista, int duracao, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao() { return duracao; }
    public String getGenero() { return genero; }

    public String formatarDuracao() {
        int minutos = duracao / 60;
        int segs = duracao % 60;
        return String.format("%d:%02d", minutos, segs);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s",
            titulo, artista, formatarDuracao(), genero);
    }
}

class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    public String getNome() { return nome; }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
    }

    public void listarMusicas() {
        if (musicas.isEmpty()) {
            System.out.println("Nenhuma música na playlist.");
            return;
        }
        System.out.println("\n--- Playlist: " + nome + " ---");
        for (int i = 0; i < musicas.size(); i++) {
            System.out.println((i + 1) + ". " + musicas.get(i));
        }
    }

    public ArrayList<Musica> buscarPorArtista(String artista) {
        ArrayList<Musica> resultado = new ArrayList<>();
        for (Musica m : musicas) {
            if (m.getArtista().toLowerCase().contains(artista.toLowerCase())) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public ArrayList<Musica> buscarPorGenero(String genero) {
        ArrayList<Musica> resultado = new ArrayList<>();
        for (Musica m : musicas) {
            if (m.getGenero().equalsIgnoreCase(genero)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public int calcularDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracao();
        }
        return total;
    }
}

class Usuario {
    private String nome;
    private ArrayList<Playlist> playlists;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<>();
    }

    public void criarPlaylist(String nomePlaylist) {
        playlists.add(new Playlist(nomePlaylist));
    }

    public Playlist getPlaylist(String nomePlaylist) {
        for (Playlist p : playlists) {
            if (p.getNome().equalsIgnoreCase(nomePlaylist)) {
                return p;
            }
        }
        return null;
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) {
            System.out.println("Nenhuma playlist criada.");
            return;
        }
        System.out.println("\nPlaylists de " + nome + ":");
        for (Playlist p : playlists) {
            System.out.println("- " + p.getNome());
        }
    }
}

public class StreamingMusica {
    static Scanner scanner = new Scanner(System.in);
    static Usuario usuario = new Usuario("Isaac");

    public static void main(String[] args) {
        usuario.criarPlaylist("Favoritas");
        Playlist favoritas = usuario.getPlaylist("Favoritas");

        // adicionando músicas de teste
        favoritas.adicionarMusica(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        favoritas.adicionarMusica(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
        favoritas.adicionarMusica(new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock"));

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao, favoritas);
        } while (opcao != 0);

        System.out.println("\n🎵 Obrigado por usar o Sistema de Streaming! Até logo! 🎵");
        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎵 SISTEMA DE STREAMING DE MÚSICA 🎵");
        System.out.println("=".repeat(50));
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar músicas da playlist");
        System.out.println("3. Buscar música por artista");
        System.out.println("4. Buscar música por gênero");
        System.out.println("5. Criar playlist");
        System.out.println("6. Gerenciar playlist");
        System.out.println("7. Exibir estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void processarOpcao(int opcao, Playlist playlist) {
        switch (opcao) {
            case 1: cadastrarMusica(playlist); break;
            case 2: playlist.listarMusicas(); break;
            case 3: buscarPorArtista(playlist); break;
            case 4: buscarPorGenero(playlist); break;
            case 5: exibirEstatisticas(playlist); break;
            case 0: break;
            default: System.out.println("❌ Opção inválida!");
        }
    }

    public static void cadastrarMusica(Playlist playlist) {
        System.out.println("\n--- CADASTRAR MÚSICA ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine().trim();
        System.out.print("Artista: ");
        String artista = scanner.nextLine().trim();
        System.out.print("Duração (em segundos): ");
        int duracao = Integer.parseInt(scanner.nextLine());
        System.out.print("Gênero: ");
        String genero = scanner.nextLine().trim();

        playlist.adicionarMusica(new Musica(titulo, artista, duracao, genero));
        System.out.println("✅ Música cadastrada com sucesso!");
    }

    public static void buscarPorArtista(Playlist playlist) {
        System.out.print("\nDigite o nome do artista: ");
        String artista = scanner.nextLine();
        ArrayList<Musica> resultado = playlist.buscarPorArtista(artista);
        if (resultado.isEmpty()) {
            System.out.println("❌ Nenhuma música encontrada.");
        } else {
            System.out.println("\nMúsicas encontradas:");
            for (Musica m : resultado) {
                System.out.println("- " + m);
            }
        }
    }

    public static void buscarPorGenero(Playlist playlist) {
        System.out.print("\nDigite o gênero: ");
        String genero = scanner.nextLine();
        ArrayList<Musica> resultado = playlist.buscarPorGenero(genero);
        if (resultado.isEmpty()) {
            System.out.println("❌ Nenhuma música encontrada.");
        } else {
            System.out.println("\nMúsicas encontradas:");
            for (Musica m : resultado) {
                System.out.println("- " + m);
            }
        }
    }

    public static void exibirEstatisticas(Playlist playlist) {
        int total = playlist.calcularDuracaoTotal();
        System.out.println("\n--- ESTATÍSTICAS ---");
        System.out.println("Total de músicas: " + playlist.buscarPorArtista("").size());
        System.out.println("Duração total: " + (total / 60) + " min " + (total % 60) + " seg");
    }
}
