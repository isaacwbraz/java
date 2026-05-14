package src.br.com.streaming.modelo;

import java.util.ArrayList;

public class Usuario {
    protected String nome;
    protected String email;
    protected ArrayList<Playlist> playlists;
    protected ArrayList<Musica> historico;

    public Usuario(String nome, String email) {
    this.nome = nome;
    this.email = email;
    this.playlists = new ArrayList<>();
    this.historico = new ArrayList<>();
    }

    public void exibirMenu() {
        System.out.println("\n--- Menu Principal ---");
    }

    public void exibirHistorico() {
        System.out.println("\n--- 📜 SEU HISTÓRICO DE REPRODUÇÃO ---");
        if (historico.isEmpty()) {
            System.out.println("Você ainda não ouviu nenhuma música.");
        } else {
            for (int i = 0; i < historico.size(); i++) {
                // Aqui ele usa o toString() da classe Musica que você já fez
                System.out.println((i + 1) + ". " + historico.get(i));
            }
        }
    }

    public void criarPlaylist(String nomePlaylist) {
        playlists.add(new PlaylistPersonalizada(nomePlaylist));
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

    public ArrayList<Playlist> getPlaylists(){
        return playlists;
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public void setNome(String nome) {
    this.nome = nome;
    }

    public void setEmail(String email) {
    if (email.contains("@")) {
        this.email = email;
    } else {
        System.out.println("E-mail inválido!");
    }
}

    public ArrayList<Musica> getHistorico() {
    return historico;
}
}
