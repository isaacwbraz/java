package facul;

class Musica {
    private String titulo;
    private String artista;
    private int duracao;
    private String genero;

    public Musica(String titulo, String artista, int duracao, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracao(duracao);
        setGenero(genero);
    }

    // Getters
    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracao() { return duracao; }
    public String getGenero() { return genero; }

    // Setters com validação
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser nulo, vazio ou conter apenas espaços");
        }
        this.titulo = titulo.trim();
    }

    public void setArtista(String artista) {
        if (artista == null || artista.trim().isEmpty()) {
            throw new IllegalArgumentException("Artista não pode ser nulo, vazio ou conter apenas espaços");
        }
        this.artista = artista.trim();
    }

    public void setDuracao(int duracao) {
        if (duracao <= 0 || duracao >= 3600) {
            throw new IllegalArgumentException("Duração deve ser maior que 0 e menor que 3600 segundos");
        }
        this.duracao = duracao;
    }

    public void setGenero(String genero) {
        String[] generosValidos = {"Pop", "Rock", "Jazz", "Eletrônica", "Hip-Hop", "Clássica"};
        boolean generoValido = false;
        for (String g : generosValidos) {
            if (g.equalsIgnoreCase(genero)) {
                generoValido = true;
                break;
            }
        }
        if (!generoValido) {
            throw new IllegalArgumentException("Gênero inválido. Valores aceitos: Pop, Rock, Jazz, Eletrônica, Hip-Hop, Clássica");
        }
        this.genero = genero.substring(0, 1).toUpperCase() + genero.substring(1).toLowerCase();
    }

    public String formatarDuracao() {
        int minutos = duracao / 60;
        int segs = duracao % 60;
        return String.format("%d:%02d", minutos, segs);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s", titulo, artista, formatarDuracao(), genero);
    }
}