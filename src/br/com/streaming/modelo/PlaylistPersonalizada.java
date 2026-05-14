package src.br.com.streaming.modelo;

public class PlaylistPersonalizada extends Playlist {

    public PlaylistPersonalizada(String nome) {
        super(nome);
    }

    @Override
    public void reproduzir() {
        System.out.println("👤 Playlist Criada por Usuário: \"" + nome + "\"");
        super.reproduzir();
    }
}
