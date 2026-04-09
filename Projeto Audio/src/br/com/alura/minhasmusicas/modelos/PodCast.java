package br.com.alura.minhasmusicas.modelos;

public class PodCast extends Audio{
    private String Apresentador;
    private String descricao;

    public String getApresentador() {
        return Apresentador;
    }

    public void setApresentador(String apresentador) {
        this.Apresentador = apresentador;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    @Override
    public double getClassificacao()
    {
        if (this.getCurtida() > 500 )
            {
            return 10;
            }
        else  {
            return 8;
        }
    }
}
