package gestion_colegio;

import java.util.ArrayList;
import java.util.List;

public class ColegioServicio {
    private List<Persona> listaPersonas;

    public ColegioServicio() {
        this.listaPersonas = new ArrayList<>();
    }

    public void agregarPersona(Persona p) throws IllegalArgumentException {
        if (existeDni(p.getDni())) {
            throw new IllegalArgumentException("El DNI " + p.getDni() + " ya está registrado.");
        }
        listaPersonas.add(p);
    }

    public boolean existeDni(String dni) {
        return listaPersonas.stream().anyMatch(p -> p.getDni().equals(dni));
    }

    public Persona buscarPorDni(String dni) {
        return listaPersonas.stream()
                .filter(p -> p.getDni().equals(dni))
                .findFirst()
                .orElse(null);
    }

    public boolean eliminarPorDni(String dni) {
        return listaPersonas.removeIf(p -> p.getDni().equals(dni));
    }

    public List<Persona> obtenerTodos() {
        return listaPersonas;
    }
    
    // Aquí puedes agregar métodos para contar alumnos, docentes, promedios, etc.
}