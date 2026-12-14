package ui;

import data.GestorEntidades;
import java.awt.Dimension;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

public class MenuGUI {
    private final GestorEntidades gestor;

    public MenuGUI(GestorEntidades gestor) {
        this.gestor = gestor;
    }

    public void iniciar() {
        String[] opciones = {
            "Registrar Guía",
            "Registrar Vehículo",
            "Registrar Colaborador",
            "Ver Resumen",
            "Salir"
        };

        while (true) {
            int seleccion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una operación:",
                    "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (seleccion == 0) {
                registrarGuia();
            } else if (seleccion == 1) {
                registrarVehiculo();
            } else if (seleccion == 2) {
                registrarColaborador();
            } else if (seleccion == 3) {
                mostrarResumen();
            } else {
                break;
            }
        }
    }

    private void registrarGuia() {
        JTextField txtCodigo = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtIdiomas = new JTextField();

        Object[] campos = {
            "Código (ej. G-002):", txtCodigo,
            "Nombre:", txtNombre,
            "Idiomas (ej. Español, Inglés):", txtIdiomas
        };

        int opcion = JOptionPane.showConfirmDialog(
                null, campos, "Registrar Guía Turístico", JOptionPane.OK_CANCEL_OPTION
        );
        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String idiomas = txtIdiomas.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || idiomas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        GuiaTuristico guia = new GuiaTuristico(codigo, nombre, idiomas);
        gestor.agregarEntidad(guia);
        gestor.mostrarEnConsola();
        JOptionPane.showMessageDialog(null, "Registrado:\n" + guia.mostrarResumen());
    }

    private void registrarVehiculo() {
        JTextField txtCodigo = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtCapacidad = new JTextField();

        Object[] campos = {
            "Código (ej. V-002):", txtCodigo,
            "Modelo:", txtNombre,
            "Capacidad de pasajeros:", txtCapacidad
        };

        int opcion = JOptionPane.showConfirmDialog(
                null, campos, "Registrar Vehículo", JOptionPane.OK_CANCEL_OPTION
        );
        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String capacidadTexto = txtCapacidad.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || capacidadTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int capacidad = Integer.parseInt(capacidadTexto);
            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor a 0.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Vehiculo vehiculo = new Vehiculo(codigo, nombre, capacidad);
            gestor.agregarEntidad(vehiculo);
            gestor.mostrarEnConsola();
            JOptionPane.showMessageDialog(null, "Registrado:\n" + vehiculo.mostrarResumen());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingrese un número válido en capacidad.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void registrarColaborador() {
        JTextField txtCodigo = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtEmpresa = new JTextField();

        Object[] campos = {
            "Código (ej. C-002):", txtCodigo,
            "Nombre contacto:", txtNombre,
            "Empresa:", txtEmpresa
        };

        int opcion = JOptionPane.showConfirmDialog(
                null, campos, "Registrar Colaborador Externo", JOptionPane.OK_CANCEL_OPTION
        );
        if (opcion != JOptionPane.OK_OPTION) {
            return;
        }

        String codigo = txtCodigo.getText().trim();
        String nombre = txtNombre.getText().trim();
        String empresa = txtEmpresa.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || empresa.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ColaboradorExterno colaborador = new ColaboradorExterno(codigo, nombre, empresa);
        gestor.agregarEntidad(colaborador);
        gestor.mostrarEnConsola();
        JOptionPane.showMessageDialog(null, "Registrado:\n" + colaborador.mostrarResumen());
    }

    private void mostrarResumen() {
        String resumen = gestor.generarResumen();
        System.out.println(resumen);

        JTextArea area = new JTextArea(resumen);
        area.setEditable(false);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(560, 300));

        JOptionPane.showMessageDialog(null, scroll, "Resumen de Entidades", JOptionPane.INFORMATION_MESSAGE);
    }
}
