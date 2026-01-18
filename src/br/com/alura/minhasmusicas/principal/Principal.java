package br.com.alura.minhasmusicas.principal;

import br.com.alura.minhasmusicas.modelos.Musica;

public class Principal {
    public static void main(String[] args) {

        Musica minhaMusica = new Musica();
        minhaMusica.setTitulo("not afraid");
        minhaMusica.setCantor("Eminem");

        for(int i = 0; i < 1000; i++){
            minhaMusica.reproduz();
        }

        for(int i = 0; i < 1000; i++){}
    }
}
