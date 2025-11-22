import Projetoalura.Orbit.Sound.Verse.tiposDeAudio.ListaDeFavoritos;
import Projetoalura.Orbit.Sound.Verse.tiposDeAudio.Musicas;
import Projetoalura.Orbit.Sound.Verse.tiposDeAudio.Podcasts;

void main() {

    Musicas free_Bird = new Musicas();
    free_Bird.setTituloDoAudio("Free Bird");
    free_Bird.setBandaOuArtista("Lynyrd Skynyrd");
    free_Bird.setAlbum("Pronounced ‘Lĕh-‘nérd ‘Skin-‘nérd");
    free_Bird.setGenero("Southern Rock");

    for (int i = 0; i < 100000000; i++) {
        free_Bird.botaoDeReproduzir();
    }

    for (int i = 0; i < 1000; i++) {
        free_Bird.botaoDeCurtir();
    }

    Podcasts ticaracaticast = new Podcasts();
    ticaracaticast.setTituloDoAudio("Ticaracaticast");
    ticaracaticast.setApresentador("Márvio Lúcio e Marcos Chiesa");
    ticaracaticast.setConvidado("SGT Castro e Snider");

    for (int i = 0; i < 500000; i++) {
        ticaracaticast.botaoDeReproduzir();
    }

    for (int i = 0; i < 5000; i++) {
        ticaracaticast.botaoDeCurtir();
    }

    ListaDeFavoritos favoritos = new ListaDeFavoritos();
    favoritos.adicionaAosFavoritos(free_Bird);
    favoritos.adicionaAosFavoritos(ticaracaticast);
}
