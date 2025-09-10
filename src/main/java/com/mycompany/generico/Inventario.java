/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.generico;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author diegou
 */
public class Inventario<T extends MaterialDigital> {

    public List<T> materiales = new ArrayList<>();

    public void Agregar(T material) {
        materiales.add(material);
    }

    public void mostrarInventario() {
        for (T m : materiales) {
            m.ShowInfo();
        }
    }
}
