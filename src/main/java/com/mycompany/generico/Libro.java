/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.generico;

/**
 *
 * @author diegou
 */
public class Libro extends MaterialDigital {

    public Libro(String titulo, String autor, int año) {
        super(titulo, autor, año);
    }

    @Override
    public void ShowInfo() {
        System.out.println("Titulo: " + this.titulo + 
                           " Autor: " + this.autor + 
                           " Año: " + this.añoPublicacion);
    }
}
