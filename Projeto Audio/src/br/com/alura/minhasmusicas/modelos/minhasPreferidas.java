package br.com.alura.minhasmusicas.modelos;

public class minhasPreferidas {
    public void Incluir (Audio audio)
    {
        if  ( audio.getClassificacao() >= 9){
            System.out.println(audio.getTitulo()+ " É considerado  sucesso absoluto e preferido por todos" );

        }
        else {
            System.out.println(audio.getTitulo() + " também é um dos mais curtidos" );
        }

    }
}
