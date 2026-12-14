package model;


public class GuiaTuristico extends RecursoAgencia {
    private String idiomas;

    public GuiaTuristico(String codigo, String nombre, String idiomas) {
        super(codigo, nombre);
        this.idiomas = idiomas;
    }

    public String getIdiomas() {
        return idiomas;
    }

    @Override
    public String mostrarResumen() {
        return "[Guía Turístico] " + super.toString() + " | Idiomas: " + idiomas;
    }
}
