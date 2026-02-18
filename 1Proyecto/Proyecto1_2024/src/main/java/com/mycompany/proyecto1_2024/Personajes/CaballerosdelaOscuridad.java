/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Personajes;

/**
 *
 * @author cesar
 */
public class CaballerosdelaOscuridad extends PersonajesAbstracta{
    
    public CaballerosdelaOscuridad(String nombre, int nivel, int fuerza, int defensa, int concentracion, int espiritu, int velocidad, int puntosdevida, int exp) {
        super(nombre, nivel, fuerza, defensa, concentracion, espiritu, velocidad, puntosdevida, exp);
    }
    public void Daniototal(int dañoRecibido){
       
        puntosdevida = puntosdevida - dañoRecibido;      
        
    }  
}
