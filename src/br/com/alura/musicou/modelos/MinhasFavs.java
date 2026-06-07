package br.com.alura.musicou.modelos;

public class MinhasFavs {

    public void inclui(Audio audio){
        if(audio.getClassificacao() >= 9){
            System.out.println(audio.getTitulo() + " é muito bom amigo, pode ouvir");
        } else{
            System.out.println("esse até que é bom");
        }
    }
}
