package src.br.com.streaming.modelo;

import java.util.ArrayList;

public class PlaylistAutomatica extends Playlist {

    private String criterio;

    public PlaylistAutomatica(String nome, String criterio) {
        super(nome);
        this.criterio = criterio;
    }

    @Override
    public void reproduzir() {
        System.out.println("🎶 Reproduzindo playlist automática: " + nome);
        if (musicas.isEmpty()) {
            System.out.println("   [A playlist automática está vazia]");
        } else {
            for (Musica m : musicas) {
                System.out.println("  ▶ " + m.getTitulo() + " - " + m.getArtista());
            }
        }
    }

    public void atualizar(ArrayList<Musica> historico) {
        this.musicas.clear();
        for (Musica m : historico) {
            if (m.getGenero().equalsIgnoreCase(this.criterio)) {
                this.adicionarMusica(m);
            }
        }
    }
    
}
