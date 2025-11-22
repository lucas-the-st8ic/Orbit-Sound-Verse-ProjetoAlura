package Projetoalura.Orbit.Sound.Verse.tiposDeAudio;

public class ListaDeFavoritos {

    public void adicionaAosFavoritos(Audios faixaDeAudio){
        if (faixaDeAudio.getClassificacao() >= 9) {
            System.out.println(faixaDeAudio.getTituloDoAudio() + " está entre os favoritos do gênero.");
        } else {
            System.out.println(faixaDeAudio.getTituloDoAudio() + " está entre os top 30.");
        }
    }
}
