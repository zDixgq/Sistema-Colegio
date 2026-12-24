package gestion_colegio;

public abstract class Persona {
    private String dni, nombre, apellido, direccion, telefono;
    private int edad, nivelJerarquia;

    public Persona(String dni, String nombre, String apellido, int edad, String direccion, String telefono) {
        setDni(dni); this.nombre = nombre; this.apellido = apellido; this.edad = edad;
        this.direccion = direccion; this.telefono = telefono;
    }

    // Getters y Setters básicos
    public int getNivelJerarquia() { return nivelJerarquia; }
    protected void setNivelJerarquia(int nivel) { this.nivelJerarquia = nivel; }
    public String getDni() { return dni; }
    public int getEdad() { return edad; }
    public String getNombreCompleto() { return apellido + ", " + nombre; }
    
    public void setDni(String dni) { 
        if (!dni.matches("\\d{8}")) throw new IllegalArgumentException("DNI inválido."); 
        this.dni = dni; 
    }

  
    public abstract String getRol();
    public abstract String getDetalleEspecifico();

    @Override
    public String toString() {
        return String.format("%-12s | %-25s | %-6d | %-15s | %s", 
                dni, getNombreCompleto(), edad, getRol(), getDetalleEspecifico());
    }
}