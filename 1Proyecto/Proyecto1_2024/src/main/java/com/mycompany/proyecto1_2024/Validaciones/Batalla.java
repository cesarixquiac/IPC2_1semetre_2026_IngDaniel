/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Validaciones;
import com.mycompany.proyecto1_2024.Mapa.CasillasEspeciales;
import com.mycompany.proyecto1_2024.Proyecto1_2024;
import com.mycompany.proyecto1_2024.Mapa.Tablero;
import com.mycompany.proyecto1_2024.Personajes.Ninja;
import com.mycompany.proyecto1_2024.Personajes.MagaOscura;
import com.mycompany.proyecto1_2024.Personajes.Guerrero;
import com.mycompany.proyecto1_2024.Personajes.MagaBlanca;
import com.mycompany.proyecto1_2024.Personajes.PersonajesAbstracta;
import com.mycompany.proyecto1_2024.Personajes.CaballerosdelaOscuridad;
import java.util.Random;
import java.util.Scanner;



/**
 *
 * @author cesar
 */
public class Batalla {
    Proyecto1_2024 proyecto = new Proyecto1_2024();
   public void MenudeBatalla(){
       System.out.println("1.Atacar");
       System.out.println("2.Objeto");
       System.out.println("3.Magia( Solo para magos )");
       System.out.println("4.Saltar Turno");
        System.out.println("5.Huir de la Batalla");
        
    }
   public void StatsCaballerosdelaOscuridad(PersonajesAbstracta[] caballeros){
       for (PersonajesAbstracta personaje : caballeros) {
        personaje.MostrarEstadisticas();
        System.out.println("");
    }
       
    } 
   
    
   

   public void StatsGuerrerosdelaLuz(PersonajesAbstracta[] caballeros){
       for (PersonajesAbstracta personaje : caballeros) {
            personaje.MostrarEstadisticas();
            System.out.println("");
        }
       
    } 
   
   
   
   
   PersonajesAbstracta[] CaballerosdelaOscuridad = new PersonajesAbstracta[4];
   public void CaballerosdelaOscuridadCiudades(){
            Random random = new Random();
            

            for (int i = 0; i < CaballerosdelaOscuridad.length; i++) {
                // Generar valores aleatorios para las estadísticas
                int nivel = 1;
                int fuerza = random.nextInt(15) + 1; // Valores entre 1 y 50
                int defensa = random.nextInt(3) + 1; // Valores entre 1 y 50
                int concentracion = random.nextInt(10); // Valores entre 0 y 9
                int espiritu = random.nextInt(10); // Valores entre 0 y 9
                int velocidad = random.nextInt(10); // Valores entre 0 y 9
                int puntosdevida = random.nextInt(5) + 1; // Valores entre 1 y 100
                int puntosdemagia = random.nextInt(10) + 1; // Valores entre  1 y 50

                // Crear el caballero de la oscuridad con estadísticas aleatorias
                CaballerosdelaOscuridad[i] = new CaballerosdelaOscuridad("Caballero de la Oscuridad [" + i + "]", nivel, fuerza, defensa, concentracion, espiritu, velocidad, puntosdevida, puntosdemagia);
            }


                } 
   
   public boolean hayCaballerosConVida(PersonajesAbstracta[] caballeros) {
    for (PersonajesAbstracta caballero : caballeros) {
        if (caballero.getPuntosdevida() > 0) {
            return true; // Si encontramos un caballero con vida, retornamos true
        }
    }
    return false; // Si ningún caballero tiene vida, retornamos false
}
   
   public boolean hayGuerrerosConVida(PersonajesAbstracta[] personajes) {
    for (PersonajesAbstracta personaje : personajes) {
        if (personaje.getPuntosdevida() > 0) {
            return true; //
        }
    }
    return false; // No hay ningún personaje con puntos de vida
}
   
    /**
     * 
     * @return 
     */
    public boolean BatallaReconquistarCiudades() {
        PersonajesAbstracta[] GuerrerosdelaLuz = proyecto.getGuerrerosdelaLuz();
        CaballerosdelaOscuridadCiudades();
        do {            
            
        
        
        
         for (int i = 0; i < 4; i++) {
        System.out.println("|---------------------------------------------------------|");
        Scanner scanner = new Scanner(System.in) ;
        StatsCaballerosdelaOscuridad(CaballerosdelaOscuridad);
        System.out.println("");
         StatsGuerrerosdelaLuz(GuerrerosdelaLuz);
         System.out.println("Es el turno del Guerrero de la luz No. ["+i+"]");
         System.out.println("Ingrese uno de estos datos y luego Enter para continuar");
         MenudeBatalla();
            int Valoringresado = scanner.nextInt();
         switch (Valoringresado) {
            case 1: //Atacar
                System.out.println("A que Caballero de la Oscuridad deseas Atacar ?");
                 int NoCaballeroaAtacar = scanner.nextInt();
                if (GuerrerosdelaLuz[i] instanceof Guerrero && CaballerosdelaOscuridad[NoCaballeroaAtacar] instanceof CaballerosdelaOscuridad) {
                     int dañoTotal = ((Guerrero) GuerrerosdelaLuz[i]).Ataque(CaballerosdelaOscuridad[NoCaballeroaAtacar]);
            ((CaballerosdelaOscuridad) CaballerosdelaOscuridad[NoCaballeroaAtacar]).Daniototal(dañoTotal);
        } else if (GuerrerosdelaLuz[i] instanceof MagaBlanca && CaballerosdelaOscuridad[NoCaballeroaAtacar] instanceof CaballerosdelaOscuridad){
            int dañoTotal = ((MagaBlanca) GuerrerosdelaLuz[i]).Ataque(CaballerosdelaOscuridad[NoCaballeroaAtacar]);
            ((CaballerosdelaOscuridad) CaballerosdelaOscuridad[NoCaballeroaAtacar]).Daniototal(dañoTotal);
        }else if (GuerrerosdelaLuz[i] instanceof MagaOscura && CaballerosdelaOscuridad[NoCaballeroaAtacar] instanceof CaballerosdelaOscuridad){
            int dañoTotal = ((MagaOscura) GuerrerosdelaLuz[i]).Ataque(CaballerosdelaOscuridad[NoCaballeroaAtacar]);
            ((CaballerosdelaOscuridad) CaballerosdelaOscuridad[NoCaballeroaAtacar]).Daniototal(dañoTotal);
        }else if (GuerrerosdelaLuz[i] instanceof Ninja && CaballerosdelaOscuridad[NoCaballeroaAtacar] instanceof CaballerosdelaOscuridad){
            int dañoTotal = ((Ninja) GuerrerosdelaLuz[i]).Ataque(CaballerosdelaOscuridad[NoCaballeroaAtacar]);
            ((CaballerosdelaOscuridad) CaballerosdelaOscuridad[NoCaballeroaAtacar]).Daniototal(dañoTotal);
        }
         System.out.println("|---------------------------------------------------------|");              
                if (hayGuerrerosConVida(GuerrerosdelaLuz) == false) {
                   System.out.println("Todos los Guerreros de Luz estan exhaustos");
                   return false;
                  
                }
                 break;
            default:
                throw new AssertionError();
        }
        }
         } while  (hayCaballerosConVida(CaballerosdelaOscuridad) );

            System.out.println("Todos los Cabelleros Oscuros estan muertos");
            System.out.println("Haz Reconquistado la ciudad");
            return true;
        // Lógica para iniciar la batalla entre los personajes personaje1 y personaje2       
        
    }
   
   
   
   
   public void iniciarBatalla(PersonajesAbstracta personaje1, PersonajesAbstracta personaje2) {
        // Lógica para iniciar la batalla entre los personajes personaje1 y personaje2
        if (personaje1 instanceof Guerrero && personaje2 instanceof MagaBlanca) {
            int dañoTotal = ((Guerrero) personaje1).Ataque(personaje2);
            ((MagaBlanca) personaje2).Daniototal(dañoTotal);
        } else {
            System.out.println("No se puede iniciar la batalla entre estos dos personajes.");
        }
    }
   
}
   
   


