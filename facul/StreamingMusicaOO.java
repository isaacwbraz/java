package facul;

import java.util.ArrayList;
import java.util.Scanner;


public class StreamingMusicaOO {
    static Scanner scanner = new Scanner(System.in);
    static Usuario usuario;

 public static void main(String[] args) {
        System.out.println("🎵 BEM-VINDO AO SISTEMA DE STREAMING 🎵");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        
        System.out.println("Escolha seu plano: 1. Free | 2. Premium");
        int tipo = lerOpcao();

        if (tipo == 2) {
            System.out.println("\nEscolha o plano Premium:");
            System.out.println("1. Mensal (R$ 19,90)");
            System.out.println("2. Anual (R$ 199,00)");
            System.out.println("3. Familiar (R$ 29,90)");
            System.out.print("Escolha: ");
            int opcaoPlano = lerOpcao();
            
            String planoEscolhido = (opcaoPlano == 2) ? "Anual" : (opcaoPlano == 3) ? "Familiar" : "Mensal";
            usuario = new UsuarioPremium(nome, email, planoEscolhido);
        }else {
            usuario = new UsuarioFree(nome, email);
        }

        usuario.criarPlaylist("Favoritas");
        Playlist favoritas = usuario.getPlaylist("Favoritas");

        favoritas.adicionarMusica(new Musica("Bohemian Rhapsody", "Queen", 354, "Rock"));
        favoritas.adicionarMusica(new Musica("Billie Jean", "Michael Jackson", 293, "Pop"));
        favoritas.adicionarMusica(new Musica("Smells Like Teen Spirit", "Nirvana", 301, "Rock"));

        int opcao;
        do {
            usuario.exibirMenu(); // Agora o menu só mostra as opções!
            opcao = lerOpcao();
            processarOpcao(opcao, favoritas);
        } while (opcao != 0);

        System.out.println("\n🎵 Obrigado por usar o Sistema! Até logo! 🎵");
        scanner.close();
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
        case 1: 
            usuario.reproduzirMusica(new Musica("Musica Top", "Artista X", 200, "Pop")); 
            break;
        case 2: 
            usuario.exibirHistorico(); 
            break;
        case 3: 
            System.out.print("Nome da playlist: ");
            String nomeP = scanner.nextLine();
            // AQUI: Se for Free, ele barra se já tiver 3. Se for Premium, passa direto!
            usuario.criarPlaylist(nomeP); 
            break;
        case 4:
            if (usuario instanceof UsuarioFree) {
                fazerUpgrade();
            } else if (usuario instanceof UsuarioPremium) {
                if (!playlist.getMusicas().isEmpty()) {
            Musica m = playlist.getMusicas().get(0); 
            ((UsuarioPremium) usuario).baixarMusica(m);
        } else {
            System.out.println("Playlist vazia, não há o que baixar.");
        }
            }
            break;
        case 5:
            if (usuario instanceof UsuarioPremium) {
                ((UsuarioPremium) usuario).verMusicasBaixadas();
            } else {
                System.out.println("❌ Opção inválida para seu plano.");
            }
            break;
        case 6: 
           buscarPorArtista(playlist); 
        break;
        case 7: 
            buscarPorGenero(playlist); 
        break;
        case 0: break;
        default: System.out.println("❌ Opção inválida!");
    }
}

    public static void fazerUpgrade() {
    System.out.println("\n" + "=".repeat(30));
    System.out.println("💎 UPGRADE PARA PREMIUM 💎");
    System.out.println("=".repeat(30));
    System.out.println("Escolha seu novo plano:");
    System.out.println("1. Mensal (R$ 19,90)");
    System.out.println("2. Anual (R$ 199,00)");
    System.out.println("3. Familiar (R$ 29,90)");
    System.out.print("Escolha: ");
    
    int escolha = lerOpcao();
    String planoEscolhido;

    switch (escolha) {
        case 2: planoEscolhido = "Anual"; break;
        case 3: planoEscolhido = "Familiar"; break;
        default: planoEscolhido = "Mensal"; break;
    }

    usuario = new UsuarioPremium(usuario.getNome(), usuario.getEmail(), planoEscolhido);

    System.out.println("\n✅ Upgrade concluído com sucesso!");
    System.out.println("🚀 Bem-vindo ao plano " + planoEscolhido + ", " + usuario.getNome() + "!");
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
