package gestion_colegio;

public class Auxiliar extends Persona {
    private String areaResponsable;

    public Auxiliar(String dni, String nombre, String apellido, int edad, String direccion, String telefono, 
                    String areaResponsable) {
        super(dni, nombre, apellido, edad, direccion, telefono);
        setAreaResponsable(areaResponsable);
        setNivelJerarquia(4); 
    }

    public String getAreaResponsable() { return areaResponsable; }
    public void setAreaResponsable(String areaResponsable) {
        if (areaResponsable == null || areaResponsable.trim().isEmpty()) {
            throw new IllegalArgumentException("El área responsable no puede estar vacía.");
        }
        this.areaResponsable = areaResponsable.trim();
    }

    @Override
    public String getRol() { return "Auxiliar"; }

    @Override
    public String getDetalleEspecifico() {
        return "Área cargo: " + areaResponsable;
    }
}