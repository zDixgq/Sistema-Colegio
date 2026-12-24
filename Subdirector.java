package gestion_colegio;

public class Subdirector extends Persona {
    private String areaGestion;

    public Subdirector(String dni, String nombre, String apellido, int edad, String direccion, String telefono, 
                       String areaGestion) {
        super(dni, nombre, apellido, edad, direccion, telefono);
        setAreaGestion(areaGestion);
        setNivelJerarquia(2); 
    }

    public String getAreaGestion() { return areaGestion; }
    public void setAreaGestion(String areaGestion) {
        if (areaGestion == null || areaGestion.trim().isEmpty()) {
            throw new IllegalArgumentException("El área de gestión no puede estar vacía.");
        }
        this.areaGestion = areaGestion.trim();
    }

    @Override
    public String getRol() { return "Subdirector"; }

    @Override
    public String getDetalleEspecifico() {
        return "Gestión: " + areaGestion;
    }
}