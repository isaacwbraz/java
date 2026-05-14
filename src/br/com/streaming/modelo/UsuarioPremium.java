package src.br.com.streaming.modelo;

import java.util.ArrayList;

public class UsuarioPremium extends Usuario{

    private String plano;
    private ArrayList<Musica> musicasBaixadas;

    public UsuarioPremium(String nome, String email,  String plano){
        super(nome, email);
        this.plano =  plano;
        this.musicasBaixadas = new ArrayList<>();
    }

    @Override
    public  void reproduzirMusica(Musica musica){
        System.out.println("🎧 [QUALIDADE ALTA] Reproduzindo:" + musica.getTitulo());
        super.reproduzirMusica(musica);
    }

    public void baixarMusica(Musica musica){
        musicasBaixadas.add(musica);
        System.out.println("📥 '" + musica.getTitulo() + "' baixada para ouvir offline!");
    }

    @Override
    public void exibirMenu() {
    System.out.println("\n--- Menu Premium ---");
    System.out.println("1. Reproduzir música (Alta Qualidade)");
    System.out.println("2. Ver histórico");
    System.out.println("3. Criar playlist (ilimitado)");
    System.out.println("4. Baixar música");
    System.out.println("5. Ver músicas baixadas");
    System.out.println("6. buscar musicas por artista");
    System.out.println("7. buscar musicas por gênero");
    System.out.println("8. 🤖 Criar playlist automática (Mix)");
    System.out.println("0. Sair");
    System.out.print("Escolha: ");
    }

    public void verMusicasBaixadas() {
        System.out.println("\n--- 📂 MÚSICAS BAIXADAS (MODO OFFLINE) ---");
        if (musicasBaixadas.isEmpty()) {
            System.out.println("Você ainda não baixou nenhuma música.");
        } else {
            for (Musica m : musicasBaixadas) {
                System.out.println("✔️ " + m.getTitulo() + " - " + m.getArtista());
            }
        }
    }
}
