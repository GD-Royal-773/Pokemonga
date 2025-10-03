/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pokemonga;

/**
 *
 * @author Royal
 */
public class Pokemonga {

    public static void main(String[] args) {
        StatsPokemonga zePilintra = new StatsPokemonga();
        zePilintra.Nome = ("ze pilintra");
        zePilintra.Vida = 50;
        zePilintra.Ataque = 10;
        zePilintra.Defesa = 10;
        zePilintra.Velocidade = 5;
        zePilintra.NumeroTurno = 0;
        
        StatsPokemonga lecaDoido = new StatsPokemonga();
        lecaDoido.Nome = ("leca doido");
        lecaDoido.Vida = 60;
        lecaDoido.Ataque = 10;
        lecaDoido.Defesa = 10;
        lecaDoido.Velocidade = 2;
        lecaDoido.NumeroTurno = 0;
        
        int contadorTurno = 2;
        while (lecaDoido.Vida != 0 & zePilintra.Vida != 0){
            
            if((contadorTurno %2)==0){
                int Bruto = zePilintra.Ataque - lecaDoido.Defesa;
                if (Bruto < 0){
                    lecaDoido.Vida = lecaDoido.Vida + Bruto;
                    System.out.println("leca Doido vida : " );
                    contadorTurno++;
                }
            }else{
                int Bruto = lecaDoido.Ataque - zePilintra.Defesa ;
                if (Bruto < 0){
                    zePilintra.Vida = zePilintra.Vida - Bruto;
                    contadorTurno++;
                }
            }  
        }
        
}
    
}