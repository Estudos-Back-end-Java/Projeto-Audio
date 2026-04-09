package br.com.alura.minhasmusicas.modelos;

public class Audio {


    private String Titulo;
    private int Duracao;
    private int TotaldeReproducao;
    private double classificacao;
    private double curtida;



    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public int getDuracao() {
        return Duracao;
    }

    public int getTotaldeReproducao() {
        return TotaldeReproducao;
    }

    public double getCurtida() {
        return curtida;
    }

    public double getClassificacao() {
        return classificacao;
    }
    public void curte()
    {
        this.curtida++;
    }
    public void reproduz()
    {
        this.TotaldeReproducao++;
    }
}
