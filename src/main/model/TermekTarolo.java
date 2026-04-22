/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.model;

import java.util.ArrayList;
import java.util.List;

public class TermekTarolo {

    private List<Termek> lista = new ArrayList<>();

    public void add(Termek t) {
        lista.add(t);
    }

    public List<Termek> getLista() {
        return lista;
    }
}
