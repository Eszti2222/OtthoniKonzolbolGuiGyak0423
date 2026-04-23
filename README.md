🧩 1. NETBEANS GUI
🎯 Alap komponensek (Palette bal oldalon)
🟦 Alap elemek:
JButton → gomb
JTextArea → több soros szöveg
JTextField → egy soros input
JLabel → szöveg kiírás
JPanel → csoportosítás
🖱️ ESEMÉNYKEZELÉS (addActionListener)
👉 Hol van?
kattints a gombra (pl. btnSzamol)
jobb oldalon → Properties
menj: Events
keresd: actionPerformed
kattints a ... gombra

👉 NetBeans generálja:

private void btnSzamolActionPerformed(java.awt.event.ActionEvent evt) {
    
}
🎨 BORDER (keret)
kattints pl. JPanel-re
Properties
keresd: border
kattints ...

👉 választható:

LineBorder
TitledBorder (címkés keret)
📏 ABLAK MÉRET

Két mód:

1️⃣ Design nézet:
húzd az ablak szélét
2️⃣ Code:
setSize(500, 400);
🏷️ ABLAK NEVE

Properties → title

vagy kódban:

setTitle("Termékek");
📍 ABLAK POZÍCIÓ

Középre:

setLocationRelativeTo(null);
🧠 2. README / ÖSSZEFOGLALÓ (Ezt tanuld!)
📌 Feladat célja

MVC struktúrában:

fájl beolvasás
adatok feldolgozása
GUI + konzol megjelenítés
🧱 Felépítés
MODEL
Termek → adat
TermekTarolo → lista
TermekMuveletek → logika
CONTROLLER
vezérli a folyamatot
összeköti a View-t és Model-t
VIEW
KonzolView → kiírás
GuiView → megjelenítés
🔄 Konzol → GUI átírás
| Konzol             | GUI               |
| ------------------ | ----------------- |
| System.out.println | JTextArea.setText |
| Scanner input      | JButton           |
| függvény hívás     | ActionListener    |

🎮 GUI működés
Beolvasás → fájl betölt
Számolás → eredmény számol
Megjelenítés → JTextArea
🧪 3. A TE GuiView KÓDOD MAGYARÁZATA (SORONKÉNT)
🔹 CLASS
public class GuiView extends javax.swing.JFrame

👉 Ez egy ablak (JFrame)

🔹 KONSTRUKTOR
public GuiView() {
    initComponents();
}

👉 amikor létrejön az ablak → meghívja az automatikus GUI építőt

🔹 GETTEREK
public javax.swing.JButton getBeolvasBtn()

👉 a controller innen éri el a gombot

🔹 MEGJELENÍTÉS
public void megjelenit(...)

👉 ide jön az eredmény
👉 összeállít egy String-et
👉 kiírja TextArea-ba

🔹 initComponents()
private void initComponents()

👉 EZ A NETBEANS GENERÁLT KÓD
👉 itt történik:

komponensek létrehozása
layout beállítás
gombok elhelyezése

👉 ❗ ezt nem módosítjuk

🔹 TEXTAREA
textArea = new javax.swing.JTextArea();

👉 ez a szövegmező

🔹 GOMBOK
btnBeolvas = new javax.swing.JButton();

👉 ezek a gombok

🔹 MENÜ
jMenuBar1 = new javax.swing.JMenuBar();

👉 felső menüsor

🔹 KILÉPÉS ESEMÉNY
mnuiKilepesActionPerformed(...)

👉 amikor kattintasz:

JOptionPane.showConfirmDialog(...)

👉 felugró ablak

🔹 LAYOUT
GroupLayout

👉 ez rendezi el az elemeket
👉 ezt nem kell értened mélyen

🔹 pack()
pack();

👉 méretet optimalizál

🔹 MAIN METÓDUS
public static void main(String args[])

👉 külön futtatásra jó
👉 de nálad a controller indít

🔹 VARIABLES DECLARATION
private javax.swing.JButton btnBeolvas;

👉 itt vannak az elemek változói

👉 ❗ ezt sem szerkesztjük kézzel

🏆 4. LÉNYEG (Ezt jegyezd meg!)
GUI alap:
JFrame → ablak
JButton → esemény
JTextArea → output
JMenu → menü
MVC:
Model → adat
View → megjelenítés
Controller → logika
