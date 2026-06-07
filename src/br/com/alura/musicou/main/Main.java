package br.com.alura.musicou.main;

import br.com.alura.musicou.modelos.MinhasFavs;
import br.com.alura.musicou.modelos.Musica;
import br.com.alura.musicou.modelos.Podcast;

public class Main{
   public static void main(String[] args) {

       Musica musica1 = new Musica();
       Podcast podcast1 = new Podcast();

       musica1.setTitulo("Será");
       musica1.setArtista("legião urbana");

       for (int i = 0; i < 1002; i++) {
           musica1.reproduz();
       }

       for (int i = 0; i < 100 ; i++) {
           musica1.curtir();
       }

       podcast1.setTitulo("Balela");
       podcast1.setHost("Zero e Calango");

       for (int i = 0; i < 500; i++) {
           podcast1.reproduz();
       }

       for (int i = 0; i < 260; i++) {
           podcast1.curtir();
       }

       musica1.fichaTecnica();
       podcast1.fichaTecnica();

       MinhasFavs fav = new MinhasFavs();
       fav.inclui(musica1);
       fav.inclui(podcast1);

    }
}


