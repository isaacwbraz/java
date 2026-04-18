package facul;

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
}
