package src.br.com.streaming.modelo;

public class UsuarioFree extends Usuario{
    
    public UsuarioFree(String  nome, String email){
        super(nome, email);
    }

    @Override
    public void criarPlaylist(String nomePlaylist) {
        if (playlists.size() < 3) {
            super.criarPlaylist(nomePlaylist); 
            System.out.println("✅ Playlist criada com sucesso!");
        } else {
            System.out.println("❌ Limite Free atingido! Apenas 3 playlists permitidas.");
            System.out.println("💎 Faça upgrade para Premium para playlists ilimitadas.");
        }
    }

    @Override
    public void exibirMenu() {
    System.out.println("\n--- Menu Free ---");
    System.out.println("1. Reproduzir música");
    System.out.println("2. Ver histórico");
    System.out.println("3. Criar playlist (máx. 3)");
    System.out.println("4. 💎 Fazer upgrade para Premium");
    System.out.println("5. ver musicas baixadas (indisponível)");
    System.out.println("6. buscar musicas por artista");
    System.out.println("7. buscar musicas por gênero");
    System.out.println("8. Criar playlist automática (Novo!)");
    System.out.println("9. adicionar música à playlist");
    System.out.println("0. Sair");
    System.out.print("Escolha: ");
    }

    
}
