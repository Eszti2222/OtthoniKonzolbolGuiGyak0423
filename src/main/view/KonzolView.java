package main.view;

import java.util.Map;
import java.util.Set;

public class KonzolView {

    public void megjelenit(double maxAr, Set<String> kodok, Map<String, Double> atlagok) {
        System.out.println("Max: " + maxAr);
        System.out.println("Kódok: " + kodok);

        for (String k : atlagok.keySet()) {
            System.out.println(k + ": " + atlagok.get(k));
        }
    }

    public void kiir(String szoveg) {
        System.out.println(szoveg);
    }

    public void kiirSet(Set<String> set) {
        System.out.println("Kódok: " + set);
    }

    public void kiirMap(Map<String, Double> map) {
        for (String k : map.keySet()) {
            System.out.println(k + " -> " + map.get(k));
        }
    }
}