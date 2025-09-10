/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.generico;

/**
 *
 * @author diegou
 */
public abstract class MaterialDigital {
    
    public String titulo;
    public String autor;
    public int añoPublicacion;
    
    public MaterialDigital (String titulo, String autor, int año){
        this.titulo = titulo;
        this.autor = autor;
        this.añoPublicacion = año;
    }
    
    public abstract void ShowInfo();
}
