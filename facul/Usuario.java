package facul;

import java.util.ArrayList;

class Usuario {
    private String nome;
    private ArrayList<Playlist> playlists;

    public Usuario(String nome) {
        setNome(nome);
        this.playlists = new ArrayList<>();
    }

    // Getters
    public String getNome() { return nome; }
    public ArrayList<Playlist> getPlaylists() { return playlists; }

    // Setter com validação
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do usuário não pode ser nulo ou vazio");
        }
        this.nome = nome.trim();
    }

    public void criarPlaylist(String nomePlaylist) {
        if (nomePlaylist == null || nomePlaylist.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da playlist não pode ser nulo ou vazio");
        }
        playlists.add(new Playlist(nomePlaylist));
    }

    public Playlist getPlaylist(String nomePlaylist) {
        if (nomePlaylist == null || nomePlaylist.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da playlist não pode ser nulo ou vazio");
        }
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