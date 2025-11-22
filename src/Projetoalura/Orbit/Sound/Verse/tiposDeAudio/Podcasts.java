package Projetoalura.Orbit.Sound.Verse.tiposDeAudio;

public class Podcasts extends  Audios{
    private String Apresentador;
    private String convidado;
    private String sinopse;

    public String getApresentador() {
        return Apresentador;
    }

    public void setApresentador(String apresentador) {
        Apresentador = apresentador;
    }

    public String getConvidado() {
        return convidado;
    }

    public void setConvidado(String convidado) {
        this.convidado = convidado;
    }

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

// Método sobrescrito da classe-mãe aúdios//

    @Override
    public int getClassificacao() {
        if (this.getTotalDeCurtidas() > 500) {
            return 10;
        } else {
            return 7;
        }
    }
}
