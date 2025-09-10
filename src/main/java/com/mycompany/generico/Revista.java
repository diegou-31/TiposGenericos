/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.generico;

/**
 *
 * @author diegou
 */
public class Revista extends MaterialDigital {

    public String fotografo;

    public Revista(String titulo, String autor, int año, String fotografo) {
        super(titulo, autor, año);
        this.fotografo = fotografo;
    }

    @Override
    public void ShowInfo() {
        System.out.println("Titulo: " + this.titulo + 
                           " Autor: " + this.autor + 
                           " Año: " + this.añoPublicacion +
                           " Fotógrafo: " + this.fotografo);
    }
}
