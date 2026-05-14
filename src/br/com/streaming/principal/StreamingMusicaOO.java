package src.br.com.streaming.principal;

import java.util.ArrayList;
import java.util.Scanner;

import src.br.com.streaming.modelo.*;



public class StreamingMusicaOO {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Usuario> listaUsuarios = new ArrayList<>(); 
    static Usuario usuarioLogado = null;
    static Usuario usuario;

public static void main(String[] args) {
    int opcao;
    do {
        if (usuarioLogado == null) {
            System.out.println("\n=== 🎵 SISTEMA DE STREAMING ===");
            System.out.println("1. Criar novo usuário");
            System.out.println("2. Login");
            System.out.println("3. Listar usuários");
            System.out.println("4. Exibir estatísticas do sistema (ADM)");
            System.out.println("0. Sair do Programa");
            System.out.print("Escolha: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> cadastrarNovoUsuario();
                case 2 -> fazerLogin();
                case 3 -> listarUsuarios();
                case 4 -> exibirEstatisticasSistema();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("❌ Opção inválida!");
            }
        } else {
            usuarioLogado.exibirMenu();
            opcao = lerOpcao();
            
            if (opcao == 0) {
                usuarioLogado = null;
                System.out.println("Saindo da conta...");
            } else {
                processarOpcao(opcao, usuarioLogado.getPlaylist("Favoritas"));
            }
        }
    } while (opcao != 0 || usuarioLogado != null);
    
    scanner.close();
    }

    public static void listarUsuarios() {
    if (listaUsuarios.isEmpty()) {
        System.out.println("\n❌ Nenhum usuário cadastrado.");
        return;
    }
    System.out.println("\n--- 👥 USUÁRIOS NO SISTEMA ---");
    for (int i = 0; i < listaUsuarios.size(); i++) {
        Usuario u = listaUsuarios.get(i);
        String tipo = (u instanceof UsuarioPremium) ? "Premium" : "Free";
        System.out.println((i + 1) + ". " + u.getNome() + " [" + tipo + "]");
    }
}

    public static void cadastrarNovoUsuario() {
    System.out.println("\n--- 📝 CADASTRO DE NOVO USUÁRIO ---");
    System.out.print("Nome: ");
    String nome = scanner.nextLine();
    System.out.print("E-mail: ");
    String email = scanner.nextLine();
    
    System.out.println("Escolha seu plano: 1. Free | 2. Premium");
    int tipo = lerOpcao();

    Usuario novoUsuario;

    if (tipo == 2) {
        System.out.println("\nEscolha o plano Premium:");
        System.out.println("1. Mensal (R$ 19,90) | 2. Anual (R$ 199,00) | 3. Familiar (R$ 29,90)");
        int opcaoPlano = lerOpcao();
        String planoEscolhido = (opcaoPlano == 2) ? "Anual" : (opcaoPlano == 3) ? "Familiar" : "Mensal";
        
        novoUsuario = new UsuarioPremium(nome, email, planoEscolhido);
    } else {
        novoUsuario = new UsuarioFree(nome, email);
    }

    listaUsuarios.add(novoUsuario);
    novoUsuario.criarPlaylist("Favoritas"); 
    
    System.out.println("✅ " + nome + " cadastrado com sucesso!");
}

public static void fazerLogin() {
    if (listaUsuarios.isEmpty()) {
        System.out.println("❌ Nenhum usuário cadastrado.");
        return;
    }

    System.out.println("\n--- 🔑 LOGIN ---");
    for (int i = 0; i < listaUsuarios.size(); i++) {
        System.out.println((i + 1) + ". " + listaUsuarios.get(i).getNome());
    }
    System.out.print("Escolha o usuário: ");
    int escolha = lerOpcao() - 1;

    if (escolha >= 0 && escolha < listaUsuarios.size()) {
        usuarioLogado = listaUsuarios.get(escolha);
        System.out.println("✅ Bem-vindo, " + usuarioLogado.getNome() + "!");
    } else {
        System.out.println("❌ Usuário inválido.");
    }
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
            usuarioLogado.reproduzirMusica(new Musica("Musica Top", "Artista X", 200, "Pop")); 
            break;
        case 2: 
            usuarioLogado.exibirHistorico(); 
            break;
        case 3: 
            System.out.print("Nome da playlist: ");
            String nomeP = scanner.nextLine();
            Playlist personalizada = new PlaylistPersonalizada(nomeP);
            usuarioLogado.getPlaylists().add(personalizada); 
            break;
        case 4:
            if (usuarioLogado instanceof UsuarioFree) {
                fazerUpgrade();
            } else if (usuarioLogado instanceof UsuarioPremium) {
                if (!playlist.getMusicas().isEmpty()) {
            Musica m = playlist.getMusicas().get(0); 
            ((UsuarioPremium) usuarioLogado).baixar(m);
        } else {
            System.out.println("Playlist vazia, não há o que baixar.");
        }
            }
            break;
        case 5:
            if (usuarioLogado instanceof UsuarioPremium) {
                ((UsuarioPremium) usuarioLogado).verMusicasBaixadas();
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
        case 8: 
            System.out.print("Deseja um Mix de qual gênero? ");
            String gen = scanner.nextLine();
            PlaylistAutomatica automatica = new PlaylistAutomatica("Mix de " + gen, gen);
            automatica.atualizar(usuarioLogado.getHistorico());
            usuarioLogado.getPlaylists().add(automatica);
            System.out.println("🤖 Sistema: Sua playlist automática está pronta!");
            break;
        case 9: 
            System.out.println("\n--- ADICIONAR MÚSICA À PLAYLIST ---");
            for (int i = 0; i < usuarioLogado.getPlaylists().size(); i++) {
                System.out.println(i + ". " + usuarioLogado.getPlaylists().get(i).getNome());
            }
            System.out.print("Escolha a playlist (índice): ");
            int indiceP = Integer.parseInt(scanner.nextLine());

            if (indiceP >= 0 && indiceP < usuarioLogado.getPlaylists().size()) {
                Playlist selecionada = usuarioLogado.getPlaylists().get(indiceP);
    
                cadastrarMusica(selecionada); 
            } else {
                System.out.println("❌ Playlist inválida.");
            }
            break;
        case 0: break;
        default: System.out.println("❌ Opção inválida!");
    }
}

    public static void fazerUpgrade() {
    System.out.println("\n" + "================================");
    System.out.println("💎 UPGRADE PARA PREMIUM 💎");
    System.out.println("===============================");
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

    usuarioLogado = new UsuarioPremium(usuarioLogado.getNome(), usuarioLogado.getEmail(), planoEscolhido);

    System.out.println("\n✅ Upgrade concluído com sucesso!");
    System.out.println("🚀 Bem1-vindo ao plano " + planoEscolhido + ", " + usuarioLogado.getNome() + "!");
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
        int total = playlist.getDuracaoTotal();
        System.out.println("\n--- ESTATÍSTICAS ---");
        System.out.println("Total de músicas: " + playlist.buscarPorArtista("").size());
        System.out.println("Duração total: " + (total / 60) + " min " + (total % 60) + " seg");
    }

    public static void exibirEstatisticasGerais() {
    System.out.println("\n" + "=".repeat(30));
    System.out.println("📊 ESTATÍSTICAS DO SISTEMA 📊");
    System.out.println("=".repeat(30));

    int totalFree = 0;
    int totalPremium = 0;

    for (Usuario u : listaUsuarios) {
        if (u instanceof UsuarioPremium) totalPremium++;
        else totalFree++;
    }

    System.out.println("Total de Usuários: " + listaUsuarios.size());
    System.out.println("• Clientes Free: " + totalFree);
    System.out.println("• Clientes Premium: " + totalPremium);
    
    System.out.println("=".repeat(30));
    }

    public static void exibirEstatisticasSistema() {
    int totalFree = 0;
    int totalPremium = 0;
    int reproFree = 0;
    int reproPremium = 0;

    for (Usuario u : listaUsuarios) {
        if (u instanceof UsuarioFree) {
            totalFree++;
            reproFree += u.getHistorico().size();
        } else if (u instanceof UsuarioPremium) {
            totalPremium++;
            reproPremium += u.getHistorico().size();
        }
    }

    int totalUsuarios = totalFree + totalPremium;
    int totalReproducoes = reproFree + reproPremium;

    double percFree = totalReproducoes > 0 ? (reproFree * 100.0) / totalReproducoes : 0;
    double percPremium = totalReproducoes > 0 ? (reproPremium * 100.0) / totalReproducoes : 0;

    int anunciosExibidos = reproFree; 

    System.out.println("\n=== ESTATÍSTICAS DO SISTEMA ===");
    System.out.println("Total de usuários: " + totalUsuarios);
    System.out.println("- Free: " + totalFree + " usuários");
    System.out.println("- Premium: " + totalPremium + " usuários");

    System.out.println("\nReproduções totais: " + totalReproducoes);
    System.out.printf("- Free: %d reproduções (%.0f%%)\n", reproFree, percFree);
    System.out.printf("- Premium: %d reproduções (%.0f%%)\n", reproPremium, percPremium);

    System.out.println("\nAnúncios exibidos: " + anunciosExibidos);
    System.out.println("===============================");
}
}
