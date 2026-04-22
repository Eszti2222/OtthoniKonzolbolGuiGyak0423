package main.controller;

import main.model.Termek;
import main.model.TermekMuveletek;
import main.model.TermekTarolo;
import main.view.GuiView;
import main.view.KonzolView;

import java.util.Map;
import java.util.TreeMap;

public class TermekController {

    private TermekTarolo tarolo;
    private TermekMuveletek muveletek;
    private KonzolView view;
    private TermekBeolvaso beolvaso;
    private GuiView gui;

    public TermekController() {
        tarolo = new TermekTarolo();
        muveletek = new TermekMuveletek(tarolo);
        view = new KonzolView();
        beolvaso = new TermekBeolvaso();
        gui = new GuiView();

        init();
    }

    public void futtat() {

        // beolvasás
        beolvaso.beolvas("termekek.txt", tarolo);

        // műveletek + kiírás
        view.kiir("Max ár: " + muveletek.maxAr());
        view.kiir("Min ár: " + muveletek.minAr());

        view.kiirSet(muveletek.kulonbozoKodok());
        view.kiirMap(muveletek.atlagArak());

        muveletek.arNovel();
    }

    private void init() {
        gui.getBeolvasBtn().addActionListener(e -> {
            beolvaso.beolvas("termekek.txt", tarolo);
            Map<String, Double> ujArak = new TreeMap<>();
            muveletek.arNovel();
            for (Termek t : tarolo.getLista()) {
                ujArak.put(t.getKod(), t.getAr());
            }
            gui.megjelenit((muveletek.maxAr()), muveletek.kulonbozoKodok(), muveletek.atlagArak(), ujArak);
        });
        gui.setVisible(true);

        gui.getSzamolBtn().addActionListener(e -> {

            Map<String, Double> ujArak = new TreeMap<>();

            muveletek.arNovel();

            for (Termek t : tarolo.getLista()) {
                ujArak.put(t.getKod(), t.getAr());
            }

            gui.megjelenit(
                    muveletek.maxAr(),
                    muveletek.kulonbozoKodok(),
                    muveletek.atlagArak(),
                    ujArak
            );
        });
    }

}
