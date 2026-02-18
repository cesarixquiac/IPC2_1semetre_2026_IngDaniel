/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Personajes;

/**
 *
 * @author cesar
 */
public class Guerrero extends PersonajesAbstracta{
    
    
      public Guerrero(String nombre, int nivel, int fuerza, int defensa , int concentracion, int espiritu, int velocidad, int puntosdevida,int exp) {
        super(nombre, nivel, fuerza, defensa, concentracion, espiritu, velocidad, puntosdevida, exp);
    }
      
      public int Ataque(PersonajesAbstracta Enemigo){
        int Dañototal = fuerza- Enemigo.getDefensa();
           System.out.println(Enemigo.getNombre()+" Ha recibido un daño total de "+Dañototal);
        return Dañototal;
        }
      
      public void Daniototal(int dañoRecibido){
       
        puntosdevida = puntosdevida - dañoRecibido;      
        
    }  
}
