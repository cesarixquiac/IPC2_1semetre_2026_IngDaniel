/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1_2024.Mapa;

import java.util.Random;
import java.util.Scanner;
import com.mycompany.proyecto1_2024.Proyecto1_2024;
import com.mycompany.proyecto1_2024.Validaciones.Batalla;

/**
 *
 * @author cesar
 */
public class Tablero  {
    Random random = new Random() ;
    CasillaZonas casillaZonas = new CasillaZonas();
    CasillaJugador casillaJugador = new CasillaJugador();
    CasillasEspeciales casillasEspeciales = new CasillasEspeciales();
     Batalla batalla = new Batalla();
     int Tamanio;
      int CantidaddeCiudadesaReconquistar;
     int NumeroAleatorioTablero ;
     String[][] tablero;
     int PosicionXJugador ;
     int PosicionYJugador ;
    
    void DimensionesTablero() { //Dimensiones Aleatorias del tablero 7x7 10x10 12x12
         NumeroAleatorioTablero = random.nextInt(3) ;
          switch (NumeroAleatorioTablero) {
            case 0 -> Tamanio  = 7;
            case 1 -> Tamanio  = 10;
            case 2 -> Tamanio  = 12;
            default -> System.out.println("Número no válido");
        }
       tablero = new String[Tamanio][Tamanio];
    }
    
    void CiudadesaReconquistar() { //Ciudades a reconquistar 
        CantidaddeCiudadesaReconquistar = random.nextInt(3) + 3; // Genera un número aleatorio entre 0 y 2, luego le suma 3(3,4,5)
       
        for (int i = 0; i < CantidaddeCiudadesaReconquistar ; i++) {
            
            int x = random.nextInt(Tamanio);
            int y = random.nextInt(Tamanio);

            tablero[x][y] = casillasEspeciales.Icono3();
        }
    }
    
    void Tienda() { //Ciudades a reconquistar 
        int x = random.nextInt(Tamanio);
        int y = random.nextInt(Tamanio);

            tablero[x][y] = casillasEspeciales.Icono1();
    }
    
    void Posada() { //Ciudades a reconquistar 
        int x = random.nextInt(Tamanio);
        int y = random.nextInt(Tamanio);

            tablero[x][y] = casillasEspeciales.Icono2();
    }
    
    
    
    
  
    
     void CrearTablero() {
        DimensionesTablero(); 
        for (int i = 0; i < Tamanio; i++) {
        for (int j = 0; j < Tamanio; j++) {
            
               tablero[i][j] = casillaZonas.Icono1();
        }
    }
    }
     
    public void MostrarTablero() {
          System.out.println("Ciudades a Reconquistar Generadas " + CantidaddeCiudadesaReconquistar);
         System.out.println("El Tablero sera de "+Tamanio+"x"+Tamanio);
        for (int x = 0; x < Tamanio; x++) {
        for (int y = 0; y < Tamanio; y++) {
            
                 System.out.print(tablero[x][y]) ;
        }
        System.out.println();
    }
    }
     
      void ZonaDebil() { //0.5 de creacion de ZonasFuertes
        for (int i = 0; i < (Tamanio * Tamanio) / 2; i++) {
            
            int x = random.nextInt(Tamanio);
            int y = random.nextInt(Tamanio);

            tablero[x][y] = casillaZonas.Icono2();
        }
    }
      
      void ZonaFuerte() { //0.25 de creacion de ZonasFuertes
        for (int i = 0; i < (Tamanio * Tamanio) / 4; i++) {
            
            int x = random.nextInt(Tamanio);
            int y = random.nextInt(Tamanio);

            tablero[x][y] = casillaZonas.Icono3();
        }
    }
      
    void Jugador() { //Agregar jugador de forma Aleatoria 
           int x = random.nextInt(Tamanio);
            int y = random.nextInt(Tamanio);
            tablero[x][y] = casillaJugador.Icono1();
             PosicionXJugador = x;
             PosicionYJugador = y;
    }
    
    public void MovimientosJugador(String DatoIngresado) { //Movimientosd del Jugador
          switch (DatoIngresado) {
            case "w":
                MoverJugadorArriba();
                break;
             case "s":
                 MoverJugadorAbajo();
                break;
            case "d":
                 MoverJugadorDerecha();
                break;
            case "a":
                 MoverJugadorIzquierda();
                break;
            case "exit":
                 Proyecto1_2024.MenuInicial();
                break;
            default:
                throw new AssertionError();
        }
    }
    
                        public void ValidaciondeTienda(){ //Verifica la siguiente casilla si es una T 
                            if (valorCasillaSiguiente.equals(casillasEspeciales.Icono1())) {
                                System.out.println("Bienvenido a la Tienda");
                                System.out.println("1.Deseas Vender");
                                System.out.println("2.o Comprar");
                                 System.out.println("0.Salir Tienda");
                                  Scanner scanner = new Scanner(System.in) ;
                                  String DatoIngresado = scanner.nextLine();
                                    switch (DatoIngresado) {
                                        case "0":
                                           clearScreen();
                                           MostrarTablero();
                                            break;
                                         case "1":
                                           clearScreen();
                                           System.out.println("Que vas a Vender");
                                           MostrarTablero();
                                            break;
                                         case "2":
                                           clearScreen();
                                           System.out.println("Que vas a Comprar");
                                           MostrarTablero();
                                            break;

                                    }
                            }
                          
    
                        };
                        
                        public void ValidaciondePosada(){ //Verifica la siguiente casilla si es una posada para Abrir el menu de Posada
                            if (valorCasillaSiguiente.equals(casillasEspeciales.Icono2())) {
                                System.out.println("Bienvenido a la Posada");
                                 System.out.println("1.Restaurar las Estadisticas de tus Guerreros por 200 de oro ");
                                 System.out.println("0.Salir de la Posada ");
                                  Scanner scanner = new Scanner(System.in) ;
                                  String DatoIngresado = scanner.nextLine();
                                    switch (DatoIngresado) {
                                        case "0":
                                            clearScreen();
                                           MostrarTablero();
                                            break;
                                         case "1":
                                             clearScreen();
                                            System.out.println("");
                                            System.out.println("Has restaurado todas las Estadisticas de tus Guerreros ");
                                            MostrarTablero();
                                            break;

                                        default:
                                            throw new AssertionError();
                                    }
                            }
                          
    
                        };
                        
                        public void ValidaciondeCiudadesaReconquistar(){ //Verifica la siguiente casilla si es una CiudadaReconquistar y ejecuta la batalla 
                            if (valorCasillaSiguiente.equals(casillasEspeciales.Icono3())) {
                                System.out.println("Acabas de entrar a una Ciudad a Reconquistar");
                                 System.out.println("Iniciando Batalla");
                                 batalla.BatallaReconquistarCiudades();
                                 if ( batalla.BatallaReconquistarCiudades()) {
                                     setValorCasillaSiguiente(casillasEspeciales.Icono4());
                                     MostrarTablero();
                            }
                            }
                          
    
                        };
      
      
    public String[][] getterTablero() {
        return tablero;
    }
    
    public String valorCasillaSiguiente=" "; //Variable para guardar la Casilla siguiente en la que el jugador se posisionara

    public String getValorCasillaSiguiente() {
        return valorCasillaSiguiente;
    }

    public void setValorCasillaSiguiente(String valorCasillaSiguiente) {
        this.valorCasillaSiguiente = valorCasillaSiguiente;
    }
   void MoverJugadorArriba() {      
       if (PosicionXJugador >0) { // Validacion para los limites del mapa 
           tablero[PosicionXJugador][PosicionYJugador] = valorCasillaSiguiente ; // se restablece el valor de la casilla anterior 
           valorCasillaSiguiente = tablero[PosicionXJugador-1][PosicionYJugador]; // se asigna el valor a la casilla que se hara el movimiento
           PosicionXJugador--; //Movimiento del jugados X o Y 
           tablero[PosicionXJugador][PosicionYJugador] = casillaJugador.Icono1(); // Nueva posicion del jugador 

       }
      
    }
   void MoverJugadorAbajo() {     // Validacion para los limites del mapa   
       if (PosicionXJugador < Tamanio-1) {
           tablero[PosicionXJugador][PosicionYJugador] = valorCasillaSiguiente ;
           valorCasillaSiguiente = tablero[PosicionXJugador+1][PosicionYJugador];
           PosicionXJugador++;
           tablero[PosicionXJugador][PosicionYJugador] = casillaJugador.Icono1();

       }
      
    }
   void MoverJugadorIzquierda() {      
       if (PosicionYJugador >0) { // Validacion para los limites del mapa 
           tablero[PosicionXJugador][PosicionYJugador] = valorCasillaSiguiente ;
           valorCasillaSiguiente = tablero[PosicionXJugador][PosicionYJugador-1];
           PosicionYJugador--;
           tablero[PosicionXJugador][PosicionYJugador] = casillaJugador.Icono1();

       }
      
    }
   void MoverJugadorDerecha() { // Validacion para los limites del mapa      
       if (PosicionYJugador < Tamanio-1) {
           tablero[PosicionXJugador][PosicionYJugador] = valorCasillaSiguiente ;
           valorCasillaSiguiente = tablero[PosicionXJugador][PosicionYJugador+1];
           PosicionYJugador++;
           tablero[PosicionXJugador][PosicionYJugador] = casillaJugador.Icono1();

       }
      
    }

    
    public Tablero(){
        CrearTablero();
        ZonaDebil();
        ZonaFuerte();
        CiudadesaReconquistar();
        Tienda();
        Posada(); 
        Jugador() ;
        MostrarTablero(); 
   }
    public  void clearScreen() {
        System.out.print("\033[H\033[2J");  
        System.out.flush();  
    }
}
