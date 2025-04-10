package Dominium;

import Interfaz.Consola;

public class Dominium {
    public static void main(){
        Juego juego = new Juego();
        juego.iniciarPartida(); // crea mapa, jugadores, etc.

        Consola consola = new Consola(juego);
        consola.ejecutar(); // inicia bucle de comandos
    }
}
