package Projetoalura.Orbit.Sound.Verse.tiposDeAudio;

public class Audios {

    private String tituloDoAudio;
    private double duracaoDoAudio;
    private int totalDeReproducoes;
    private int totalDeCurtidas;
    private int classificacao;

    public String getTituloDoAudio() {
        return tituloDoAudio;
    }

    public void setTituloDoAudio(String tituloDoAudio) {
        this.tituloDoAudio = tituloDoAudio;
    }

    public double getDuracaoDoAudio() {
        return duracaoDoAudio;
    }

    public void setDuracaoDoAudio(double duracaoDoAudio) {
        this.duracaoDoAudio = duracaoDoAudio;
    }

    public int getTotalDeReproducoes() {
        return totalDeReproducoes;
    }

    public void setTotalDeReproducoes(int totalDeReproducoes) {
        this.totalDeReproducoes = totalDeReproducoes;
    }

    public int getTotalDeCurtidas() {
        return totalDeCurtidas;
    }

    public void setTotalDeCurtidas(int totalDeCurtidas) {
        this.totalDeCurtidas = totalDeCurtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(int classificacao) {
        this.classificacao = classificacao;
    }

    public void botaoDeCurtir () {
        this.totalDeCurtidas++;
    }

    public void botaoDeReproduzir () {
        this.totalDeReproducoes++;
    }
}
