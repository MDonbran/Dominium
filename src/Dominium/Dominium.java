package Dominium;

import Interfaz.Consola;

public class Dominium {
    public static void main(){
        Juego juego = new Juego();
        Consola consola = new Consola(juego);
        consola.ejecutar(); 
    }
}
