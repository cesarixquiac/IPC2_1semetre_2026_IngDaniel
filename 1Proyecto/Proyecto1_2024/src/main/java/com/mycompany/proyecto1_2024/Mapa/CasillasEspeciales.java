/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Mapa;

/**
 *
 * @author cesar
 */
public class CasillasEspeciales extends Casilla{

       @Override // Tienda
    public String Icono1() {
      return "T";
    }

    @Override //Posada
    public String Icono2() {
        return "P";
    }

    @Override //Ciudades a reconquistar 
    public String Icono3() {
        return "\u001B[31mØ\u001B[0m";    
    }
    
     public String Icono4() {
        return "C";    
    }


    
}
