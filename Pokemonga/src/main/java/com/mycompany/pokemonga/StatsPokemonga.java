/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pokemonga;

/**
 *
 * @author Royal
 */
public class StatsPokemonga {
    ataque movimento = new ataque();
    
    String Nome;
    int Vida;
    int Ataque = movimento.dano;
    int Defesa;
    int Velocidade;
    int NumeroTurno;

    public class ataque{
        String nomeAtaque;
        int dano;
        int cura ;
        int efeito;
    }

    public String getNome() {
        return Nome;
}
    
    public int getVida() {
        return Vida;
}

    public int getAtaque() {
        return Vida;
}
    public int getDefesa() {
       return Vida;
}
}
