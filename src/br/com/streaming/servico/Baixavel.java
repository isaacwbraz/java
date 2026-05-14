package src.br.com.streaming.servico;

import src.br.com.streaming.modelo.Musica;

public interface Baixavel {
    void baixar(Musica musica);
    void removerDownload(Musica musica);
    boolean estaBaixada(Musica musica);
    int getTamanhoBaixados();
}