/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fcbarcelona;

/**
 *
 * @author dylan
 */
public class FCBarcelona {
    // Atributos del club
    private final String nombre;
    private final int fundacion;
    private final String estadio;

    // Constructor
    public FCBarcelona(String nombre, int fundacion, String estadio) {
        this.nombre = nombre;
        this.fundacion = fundacion;
        this.estadio = estadio;
    }

    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Club: " + nombre);
        System.out.println("Fundacion: " + fundacion);
        System.out.println("Estadio: " + estadio);
    }

    public static void main(String[] args) {
        // Crear objeto del FC Barcelona
        FCBarcelona barca = new FCBarcelona("FC Barcelona", 1899, "Spotify Camp Nou");

        // Mostrar información del club
        barca.mostrarInfo();

        // Lista de algunos jugadores
        String[] jugadores = {"Robert Lewandowski", "Pedri", "Raphinha", "Lamine Yamal", "Frenkie de Jong", "Joan Garcia"};

        System.out.println("\nJugadores actuales:");
        for (String jugador : jugadores) {
            System.out.println("- " + jugador);
        }
    }
}
