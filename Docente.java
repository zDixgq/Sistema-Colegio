package gestion_colegio;

public class Docente extends Persona {
    private String especialidad;
    private String curso;

    public Docente(String dni, String nombre, String apellido, int edad, String direccion, String telefono, 
                   String especialidad, String curso) {
        super(dni, nombre, apellido, edad, direccion, telefono);
        setEspecialidad(especialidad);
        setCurso(curso);
        setNivelJerarquia(3);
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía.");
        }
        this.especialidad = especialidad.trim();
    }

    public String getCurso() { return curso; }
    public void setCurso(String curso) {
        if (curso == null || curso.trim().isEmpty()) {
            throw new IllegalArgumentException("El curso asignado no puede estar vacío.");
        }
        this.curso = curso.trim();
    }

    @Override
    public String getRol() { return "Docente"; }

    @Override
    public String getDetalleEspecifico() {
        return "Espec: " + especialidad + " | Curso: " + curso;
    }
}