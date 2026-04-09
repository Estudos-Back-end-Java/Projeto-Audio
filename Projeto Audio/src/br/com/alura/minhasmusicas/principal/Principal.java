package br.com.alura.minhasmusicas.principal;
import br.com.alura.minhasmusicas.modelos.Audio;
import br.com.alura.minhasmusicas.modelos.minhasPreferidas;
import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.PodCast;

public class Principal {
    public static void main(String[] args) {
        Musica musica = new Musica();
        musica.setArtista("Queen");
        musica.setTitulo("Bohemia");
        musica.setGenero("Rock");
        for ( int i = 0; i < 1000;  i++ ) {
            musica.reproduz();
        }
        for ( int i = 0; i < 100;  i++ ) {
            musica.curte();
        }
        PodCast pod = new PodCast();
        pod.setApresentador("Igao");
        pod.setTitulo("Podpah");
        for ( int i = 0; i < 5000;  i++ ) {
            pod.reproduz();
        }
        for ( int i = 0; i < 1000;  i++ ) {
            pod.curte();

        }
        minhasPreferidas preferidas = new minhasPreferidas();;
        preferidas.Incluir(pod);
        preferidas.Incluir(musica);

    }
}