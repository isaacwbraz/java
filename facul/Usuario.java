package facul;

import java.util.ArrayList;

class Usuario {
    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historico;

    public Usuario(String nome) {
        this.nome = nome;
        this.playlists = new ArrayList<>();
    }

    public void criarPlaylist(String nomePlaylist) {
        playlists.add(new Playlist(nomePlaylist));
    }

    public void reproduzirMusica(Musica musica) {
        System.out.println("Reproduzindo: " + musica.getTitulo());
        historico.add(musica);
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

    ArrayList<Playlist> getPlaylists(){
        return playlists;
    }

    public String getNome(){
        return nome;
    }
}
