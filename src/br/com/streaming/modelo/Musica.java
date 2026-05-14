package src.br.com.streaming.modelo;

import src.br.com.streaming.servico.Reproduzivel;

public class Musica implements Reproduzivel{
    private String titulo;
    private String artista;
    private int duracao;
    private String genero;

    public Musica(String titulo, String artista, int duracao, String genero) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
        this.genero = genero;
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo: " + titulo + " - " + artista);
    }

    @Override
    public void pausar() {
        System.out.println("Pausando: " + titulo);
    }

    @Override
    public void parar() {
        System.out.println("Parando: " + titulo);
    }

    @Override
    public int getDuracaoTotal() {
        return this.duracao;
    }

    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao() { return duracao; }
    public String getGenero() { return genero; }

    public String formatarDuracao() {
        int minutos = duracao / 60;
        int segs = duracao % 60;
        return String.format("%d:%02d", minutos, segs);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s",
            titulo, artista, formatarDuracao(), genero);
    }
}
