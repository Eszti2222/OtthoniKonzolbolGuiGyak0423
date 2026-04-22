/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.controller;

import main.model.Termek;
import main.model.TermekTarolo;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class TermekBeolvaso {

    public void beolvas(String fajlNev, TermekTarolo tarolo) {
        try {
            List<String> sorok = Files.readAllLines(Paths.get(fajlNev));

            for (String sor : sorok) {
                String[] adat = sor.split(" ");
                tarolo.add(new Termek(adat[0], Double.parseDouble(adat[1])));
            }

        } catch (Exception e) {
            System.out.println("Hiba a fájl olvasásakor!");
        }
    }
}
