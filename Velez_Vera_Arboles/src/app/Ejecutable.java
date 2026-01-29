package app;

import estructura.Arbol;

public class Ejecutable {
    public static void main(String[] args) {
        Arbol arbolFrutas = new Arbol();
        
        arbolFrutas.insertar(4, "Naranja");
        arbolFrutas.insertar(8, "Manzana");
        arbolFrutas.insertar(1, "Uva");
        arbolFrutas.insertar(9, "Sandia");
        arbolFrutas.insertar(7, "Pera");
        
        
        System.out.println("\nRECORRIDO DEL PROYECTO EN PREORDEN:");
        System.out.println();
        arbolFrutas.recorrerPreorden();
 
        
    }
}