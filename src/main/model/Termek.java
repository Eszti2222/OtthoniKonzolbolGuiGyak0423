/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.model;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Termek {
    private String kod;
    private double ar;

    public Termek(String kod, double ar) {
        this.kod = kod;
        this.ar = ar;
    }

    public String getKod() {
        return kod;
    }
    public double getAr() {
        return ar;
    }

    public void setAr(double ar) {
        this.ar = ar;
    }
}
