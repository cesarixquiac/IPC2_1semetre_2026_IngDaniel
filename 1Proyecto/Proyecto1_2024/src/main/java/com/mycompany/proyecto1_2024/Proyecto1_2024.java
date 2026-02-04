/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


package com.mycompany.proyecto1_2024;

import com.mycompany.proyecto1_2024.Mapa.Tablero; 
import com.mycompany.proyecto1_2024.Personajes.PersonajesAbstracta;
import com.mycompany.proyecto1_2024.Personajes.Guerrero;
import com.mycompany.proyecto1_2024.Personajes.MagaBlanca;
import com.mycompany.proyecto1_2024.Personajes.MagaOscura;
import com.mycompany.proyecto1_2024.Personajes.Ninja;
import com.mycompany.proyecto1_2024.Validaciones.Batalla;
import java.util.Random;

import java.util.Scanner;


/**
 *
 * @author cesar
 */
public class Proyecto1_2024 {
      public static boolean Partida = false ;
      public static int EnemigosDerrotados;
      public static int CantidaddeVecesquecadaGuerreroMurio;
      public static int CantidaddeDañodecadaGuerrero;
      public static int CantidaddeCiudadesReconquistadas; 
      public static int PartidaFinalizoPorelUsuario; 
      Scanner scanner = new Scanner(System.in);
      
     public static void MenuInicial(){
            Scanner scanner = new Scanner(System.in);
           String NombrePartida ;
           int ValorIngresado ; 
           System.out.println("Bienvenido! a mi Juego RPG");
           System.out.println("1. Iniciar Partida");
           System.out.println("2. Reportes de la Ultima Partida");
           System.out.println("0. Cerrar Juego");
           System.out.println("Ingresa la Opcion que deseas Realizar");
           ValorIngresado = scanner.nextInt();
           
           switch (ValorIngresado) {
             case 1:
                 IniciarPartida();
                 break;
                 case 2:
                  //Reportes
                    Reportes();
                 break;
                 case 0:
                  //Cierre de juego
                 System.exit(0);
                 break;
             default:
                 System.out.println("No ingresó una opción válida.");
         }
          
     
     }
        static PersonajesAbstracta[] GuerrerosdelaLuz = new PersonajesAbstracta[4];
    
    public PersonajesAbstracta[] getGuerrerosdelaLuz() {
        return GuerrerosdelaLuz;
    }

    public void setGuerrerosdelaLuz(PersonajesAbstracta[] GuerrerosdelaLuz) {
        this.GuerrerosdelaLuz = GuerrerosdelaLuz;
    }
     public static void GuerrerosdelaLuz(){
            Random random = new Random();
            


        GuerrerosdelaLuz[0] = new Guerrero("Van     [0]", 1, 20, 15, 0,0,3,35,25);
        GuerrerosdelaLuz[1] = new MagaBlanca("Celes     [1]", 1, 10, 15, 25,20,2,35,25);
         GuerrerosdelaLuz[2] = new Ninja("Locke     [2]", 1, 30, 5, 0,0,5,25,25);
         GuerrerosdelaLuz[3] = new MagaOscura("Rydia     [3]", 1, 10, 15, 25,20,2,35,25);
            
    
   }
      public static String NombredelaPartida;
      public static void IniciarPartida(){
                    //se le asigna 1000 de oro
                    //se le asigna 8 pociones 
                    // 2 tiendas de campaña 
                    // 2 plumas de fenix 
                    GuerrerosdelaLuz();
                    Batalla batalla= new Batalla();
                    clearScreen();
                     Scanner scanner = new Scanner(System.in);
                        System.out.println("Ingre el nombre de la Partida");
                        NombredelaPartida = scanner.nextLine();
                        System.out.println("Nombre de la Partida: "+NombredelaPartida);
                        Tablero tablero = new Tablero() ;
                        Partida= true;
                        do {
                           
                        System.out.println("Ingrese uno de estos datos y luego enter para continuar");
                        System.out.println(" Movimientos [w]Arriba,[s]Abajo,[a]Derecha, [d]Izquierda, o [exit] Regresas al menu Principal ");
                        String Valoringresado = scanner.nextLine();
                        tablero.MovimientosJugador(Valoringresado);
                        clearScreen(); 
                        tablero.MostrarTablero();
                        tablero.ValidaciondeTienda();
                        tablero.ValidaciondePosada();
                        tablero.ValidaciondeCiudadesaReconquistar();
                            
                        
                        } while (Partida = true);
                        
       
       }
       
       static public void Reportes(){
           clearScreen();
            System.out.println("");
            System.out.println("Bienvenido! a Reportes");
            System.out.println("Nombre de la Partida: "+NombredelaPartida);
            System.out.println("EnemigosDerrotados: "+EnemigosDerrotados);
            System.out.println("Cantidad de Veces que cada Guerrero Murio: "+CantidaddeVecesquecadaGuerreroMurio);
            System.out.println("Cantidad de Ciudades Reconquistadas: "+CantidaddeCiudadesReconquistadas);
             System.out.println("Partida Finalizada por el Usuario: "+PartidaFinalizoPorelUsuario);
            MenuInicial();
            
       
       }
       
       public static void clearScreen() {
        System.out.print("\033[H\033[2J");  
        System.out.flush();  
    }
       
       
    public static void main(String[] args) {
            clearScreen() ;
            MenuInicial();
    
        
        
        
//      ;
        
        
//        Batalla batalla = new Batalla();
//        batalla.iniciarBatalla(GuerrerosDeLaLuz[0], GuerrerosDeLaLuz[1]);  
//        
////        System.out.println("");
////        ((MagaBlanca) GuerrerosDeLaLuz[1]).Daniototal(((Guerrero) GuerrerosDeLaLuz[0]).Ataque(GuerrerosDeLaLuz[1]));
////        System.out.println("");
////        GuerrerosDeLaLuz[1].MostrarEstadisticas();
//        // Mostrar las estadísticas de los personajes después de la batalla
//        for (PersonajesAbstracta personaje : GuerrerosDeLaLuz) {
//            personaje.MostrarEstadisticas();
//            System.out.println("");
//        }
    }
  
}
