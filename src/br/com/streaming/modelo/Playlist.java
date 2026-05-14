package src.br.com.streaming.modelo;

import java.util.ArrayList;

import src.br.com.streaming.servico.Reproduzivel;

public class Playlist implements Reproduzivel {
    protected String nome;
    protected ArrayList<Musica> musicas;

    public Playlist(String nome) {
        this.nome = nome;
        this.musicas = new ArrayList<>();
    }

    @Override
    public void reproduzir() {
        System.out.println("🎵 Reproduzindo playlist: " + nome);
        if (musicas.isEmpty()) {
            System.out.println("   [A playlist está vazia]");
        } else {
            for (Musica m : musicas) {
                m.reproduzir();
            }
        }
    }

    @Override
    public void pausar() {
        System.out.println("⏸️ Pausando playlist: " + nome);
    }

    @Override
    public void parar() {
        System.out.println("⏹️ Parando playlist: " + nome);
    }

    @Override
    public int getDuracaoTotal() {
        int total = 0;
        for (Musica m : musicas) {
            total += m.getDuracaoTotal();
        }
        return total;
    }

    public String getNome() { return nome; }
    public ArrayList<Musica> getMusicas() { return musicas; }
    public void adicionarMusica(Musica musica) {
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
    musicas.remove(musica);
}

    public boolean removerMusicaPorTitulo(String titulo) {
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


