package gestion_colegio;

public class Director extends Persona {
    private int añosExperiencia;

    public Director(String dni, String nombre, String apellido, int edad, String direccion, String telefono, 
                    int añosExperiencia) {
        super(dni, nombre, apellido, edad, direccion, telefono);
        setAñosExperiencia(añosExperiencia);
        setNivelJerarquia(1); 
    }

    public int getAñosExperiencia() { return añosExperiencia; }
    public void setAñosExperiencia(int añosExperiencia) {
        if (añosExperiencia < 0 || añosExperiencia > 60) {
            throw new IllegalArgumentException("Años de experiencia no válidos.");
        }
        this.añosExperiencia = añosExperiencia;
    }

    @Override
    public String getRol() { return "Director"; }

    @Override
    public String getDetalleEspecifico() {
        return "Exp: " + añosExperiencia + " años en cargos directivos";
    }
}