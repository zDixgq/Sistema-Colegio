package gestion_colegio;

public class Alumno extends Persona {
    private String codigoAlumno;
    private String grado;
    private String seccion;

    public Alumno(String dni, String nombre, String apellido, int edad, String direccion, String telefono, 
                  String codigoAlumno, String grado, String seccion) {
        super(dni, nombre, apellido, edad, direccion, telefono);
        setCodigoAlumno(codigoAlumno);
        setGrado(grado);
        setSeccion(seccion);
        setNivelJerarquia(5);
    }

    public String getCodigoAlumno() { return codigoAlumno; }
    public void setCodigoAlumno(String codigoAlumno) {
        if (codigoAlumno == null || codigoAlumno.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de alumno no puede estar vacío.");
        }
        this.codigoAlumno = codigoAlumno.trim();
    }

    public String getGrado() { return grado; }
    public void setGrado(String grado) {
        if (grado == null || grado.trim().isEmpty()) {
            throw new IllegalArgumentException("El grado no puede estar vacío.");
        }
        this.grado = grado.trim();
    }

    public String getSeccion() { return seccion; }
    public void setSeccion(String seccion) {
        if (seccion == null || seccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La sección no puede estar vacía.");
        }
        this.seccion = seccion.trim();
    }

    @Override
    public String getRol() { return "Alumno"; }

    @Override
    public String getDetalleEspecifico() {
        return "Cód: " + codigoAlumno + " | Aula: " + grado + "° " + seccion;
    }
}