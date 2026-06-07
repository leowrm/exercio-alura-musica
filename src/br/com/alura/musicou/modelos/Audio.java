package br.com.alura.musicou.modelos;

public class Audio {
    private String titulo;
    private double duracaoEmMinutos;
    private int numReproducao;
    private int curtidas;
    private int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public double getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public int getNumReproducao() {
        return numReproducao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void setDuracaoEmMinutos(double duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void curtir(){
        this.curtidas++;
    }
    public void reproduz(){
        this.numReproducao++;
    }

    public void fichaTecnica(){
        System.out.println("Nome: " + titulo + "\nDuração: " + duracaoEmMinutos + "\nNumero de reproduções: " + numReproducao + "\nCurtidas: " + curtidas);
    }


}
