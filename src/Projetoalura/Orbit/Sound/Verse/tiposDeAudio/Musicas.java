package Projetoalura.Orbit.Sound.Verse.tiposDeAudio;

public class Musicas extends  Audios {
    private String bandaOuArtista;
    private String album;
    private String genero;

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getBandaOuArtista() {
        return bandaOuArtista;
    }

    public void setBandaOuArtista(String bandaOuArtista) {
        this.bandaOuArtista = bandaOuArtista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }


    @Override
    public int getClassificacao() {
        if (this.getTotalDeReproducoes() >= 80000) {
            return 10;
        } else {
            return 6;
        }
    }
}
