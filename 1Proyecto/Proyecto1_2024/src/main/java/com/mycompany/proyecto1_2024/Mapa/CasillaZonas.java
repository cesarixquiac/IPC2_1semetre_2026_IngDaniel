/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Mapa;

/**
 *
 * @author cesar
 */
public class CasillaZonas extends Casilla{

    @Override //Zona sin enemigos
    public String Icono1() {
      return " " ; 
    }

    @Override //Zona de enemigos Debiles 
    public String Icono2() {
      return "\u001B[32m-\u001B[0m" ; 
    }

    @Override //Zona de enemigos Fuertes
    public String Icono3() {
        return "\u001B[33m*\u001B[0m" ; 
    }
    
    public String Icono4() {
        return " " ; 
    }

    
}
