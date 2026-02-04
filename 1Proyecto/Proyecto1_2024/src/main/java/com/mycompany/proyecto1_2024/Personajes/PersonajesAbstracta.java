/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Personajes;

/**
 *
 * @author cesar
 */
public abstract class  PersonajesAbstracta {
    protected String nombre;
    protected int nivel;
    protected int fuerza;
    protected int defensa;
    protected int concentracion;
    protected int espiritu;
    protected int velocidad;
     protected int exp;

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public int getPuntosdevida() {
        return puntosdevida;
    }

    public void setPuntosdevida(int puntosdevida) {
        this.puntosdevida = puntosdevida;
    }
    protected int puntosdevida;

    public int getConcentracion() {
        return concentracion;
    }

    public void setConcentracion(int concentracion) {
        this.concentracion = concentracion;
    }

    public int getEspiritu() {
        return espiritu;
    }

    public void setEspiritu(int espiritu) {
        this.espiritu = espiritu;
    }
    
        public PersonajesAbstracta(String nombre, int nivel, int fuerza, int defensa , int concentracion, int espiritu, int velocidad, int puntosdevida, int exp){
         this.nombre = nombre;
        this.nivel = nivel;
        this.fuerza = fuerza;
        this.defensa = defensa;
        this.concentracion = concentracion ; 
        this.espiritu = espiritu ; 
        this.velocidad = velocidad ; 
        this.puntosdevida = puntosdevida ;
        this.exp = exp ;
        }
        
        
    

 
 public void MostrarEstadisticas() {
        System.out.println("Nombre: " +getNombre());
        System.out.println("Nivel: " + getNivel());
        System.out.println("Fuerza: " + getFuerza());
        System.out.println("Defensa: " + getDefensa());
         System.out.println("Concentracion: " + getConcentracion());
        System.out.println("Espiritu: " + getEspiritu());
        System.out.println("Puntos de vida: " + getPuntosdevida());
        System.out.println("Exp: " + getExp());
    }
    
 public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getDefensa() {
        return defensa;
    }
    
    
     
}  
