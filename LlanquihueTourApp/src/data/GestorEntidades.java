package data;

import java.util.ArrayList;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Registrable;
import model.RutaGastronomica;
import model.ServicioTuristico;
import model.Vehiculo;


public class GestorEntidades {
    private final ArrayList<Registrable> entidades;

    public GestorEntidades() {
        this.entidades = new ArrayList<>();
        cargarDatosIniciales();
    }

    
    private void cargarDatosIniciales() {
        entidades.add(new GuiaTuristico("G-001", "Camila Soto", "Español, Inglés"));
        entidades.add(new Vehiculo("V-001", "Mercedes Sprinter", 18));
        entidades.add(new ColaboradorExterno("C-001", "Martín Rojas", "Naviera del Sur"));
        entidades.add(new RutaGastronomica("Sabores de la Cuenca", 4.5, 5));
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            entidades.add(entidad);
        }
    }

    // Recorre la colección y diferencia el comportamiento según el tipo real con instanceof
    public String generarResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ENTIDADES REGISTRADAS - LLANQUIHUE TOUR ===\n\n");

        for (Registrable entidad : entidades) {
            sb.append(entidad.mostrarResumen()).append("\n");

            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                boolean bilingue = guia.getIdiomas().contains(",");
                sb.append("  -> Detalle: ")
                  .append(bilingue ? "Apto para grupos internacionales" : "Apto para grupos locales")
                  .append("\n");

            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                String tipo = vehiculo.getCapacidad() >= 15 ? "Alta capacidad" : "Capacidad estándar";
                sb.append("  -> Detalle: Transporte de ").append(tipo).append("\n");

            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno col = (ColaboradorExterno) entidad;
                sb.append("  -> Detalle: Convenio externo con ").append(col.getEmpresa()).append("\n");

            } else if (entidad instanceof ServicioTuristico) {
                ServicioTuristico serv = (ServicioTuristico) entidad;
                String jornada = serv.getDuracionHoras() >= 4.0 ? "Jornada extendida" : "Media jornada";
                sb.append("  -> Detalle: ").append(jornada).append("\n");
            }

            sb.append("\n");
        }

        sb.append("Total de registros: ").append(entidades.size());
        return sb.toString();
    }

    public void mostrarEnConsola() {
        System.out.println(generarResumen());
    }
}
