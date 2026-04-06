package facul;

import java.util.ArrayList;

class Playlist {
    private String nome;
    private ArrayList<Musica> musicas;

    public Playlist(String nome) {
        setNome(nome);
        this.musicas = new ArrayList<>();
    }

    // Getters
    public String getNome() { return nome; }
    public ArrayList<Musica> getMusicas() { return musicas; }

    // Setter com validação
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da playlist não pode ser nulo ou vazio");
        }
        this.nome = nome.trim();
    }

    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("Não é possível adicionar música nula");
        }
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

    public void removerMusica(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("Não é possível remover música nula");
        }
        musicas.remove(musica);
    }

    public boolean removerMusicaPorTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser nulo ou vazio");
        }
        for (Musica m : musicas) {
            if (m.getTitulo().equalsIgnoreCase(titulo)) {
                musicas.remove(m);
                return true;
            }
        }
        return false;
    }

    public int calcularDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracao();
        }
        return total;
    }
}