package model;


public class Vehiculo extends RecursoAgencia {
    private int capacidad;

    public Vehiculo(String codigo, String nombre, int capacidad) {
        super(codigo, nombre);
        this.capacidad = capacidad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    @Override
    public String mostrarResumen() {
        return "[Vehículo] " + super.toString() + " | Capacidad: " + capacidad + " pasajeros";
    }
}
