package model;

public class ColaboradorExterno extends RecursoAgencia {
    private String empresa;

    public ColaboradorExterno(String codigo, String nombre, String empresa) {
        super(codigo, nombre);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    @Override
    public String mostrarResumen() {
        return "[Colaborador Externo] " + super.toString() + " | Empresa: " + empresa;
    }
}
