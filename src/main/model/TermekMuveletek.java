/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.model;

import java.util.*;

public class TermekMuveletek {

    private TermekTarolo tarolo;

    public TermekMuveletek(TermekTarolo tarolo) {
        this.tarolo = tarolo;
    }

    // MAX
    public double maxAr() {
        double max = 0;

        for (Termek t : tarolo.getLista()) {
            if (t.getAr() > max) {
                max = t.getAr();
            }
        }

        return max;
    }

    // MIN
    public double minAr() {
        if (tarolo.getLista().isEmpty()) return 0;

        double min = tarolo.getLista().get(0).getAr();

        for (Termek t : tarolo.getLista()) {
            if (t.getAr() < min) {
                min = t.getAr();
            }
        }

        return min;
    }

    // KÜLÖNBÖZŐ KÓDOK (ABC szerint)
    public Set<String> kulonbozoKodok() {
        Set<String> kodok = new TreeSet<>();

        for (Termek t : tarolo.getLista()) {
            kodok.add(t.getKod());
        }

        return kodok;
    }

    // ÁTLAG ÁR KÓDONKÉNT
    public Map<String, Double> atlagArak() {
        Map<String, Double> osszeg = new TreeMap<>();
        Map<String, Integer> db = new TreeMap<>();

        for (Termek t : tarolo.getLista()) {
            String kod = t.getKod();

            osszeg.put(kod, osszeg.getOrDefault(kod, 0.0) + t.getAr());
            db.put(kod, db.getOrDefault(kod, 0) + 1);
        }

        Map<String, Double> atlag = new TreeMap<>();

        for (String kod : osszeg.keySet()) {
            atlag.put(kod, osszeg.get(kod) / db.get(kod));
        }

        return atlag;
    }

    // TÚLTERHELÉS
    public void arNovel() {
        arNovel(10);
    }

    public void arNovel(double szazalek) {
        for (Termek t : tarolo.getLista()) {
            double ujAr = t.getAr() * (1 + szazalek / 100);
            t.setAr(ujAr);
        }
    }
}
