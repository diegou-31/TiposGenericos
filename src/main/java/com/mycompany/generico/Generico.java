/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.generico;

/**
 *
 * @author diegou
 */
public class Generico {

    public static void main(String[] args) {
        System.out.println("Hello World!");

        Inventario<MaterialDigital> inventario = new Inventario<>();
        Revista rev = new Revista("Forbes", "Alguien", 2025, "Alfonso");
        Libro libro = new Libro("La guerra de los mundos", "Daniel Zúñiga", 2023);
        inventario.Agregar(rev);
        inventario.Agregar(libro);
        System.out.println("\n--- Inventario de Material Digital ---");
        inventario.mostrarInventario();
    }
}