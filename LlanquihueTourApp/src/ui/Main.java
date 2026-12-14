package ui;

import data.GestorEntidades;

public class Main {
    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        gestor.mostrarEnConsola();

        MenuGUI menu = new MenuGUI(gestor);
        menu.iniciar();
    }
}
