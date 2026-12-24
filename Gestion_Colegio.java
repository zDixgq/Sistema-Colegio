        package gestion_colegio;

        import java.util.ArrayList;
        import java.util.List;
        import java.util.Scanner;

        public class Gestion_Colegio {

            private static List<Persona> listaPersonas = new ArrayList<>();

            public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                int opcion;

                System.out.println("=========================================");
                System.out.println("   SISTEMA DE GESTIÓN DE COLEGIO   ");
                System.out.println("=========================================");

                do {
                    mostrarMenu();
                    opcion = leerOpcionMenu(scanner);
                    procesarOpcion(opcion, scanner);
                } while (opcion != 0);

                System.out.println("\n¡Gracias por usar el sistema, causa!");
                scanner.close();
            }

            private static void mostrarMenu() {
                System.out.println("\n========== MENÚ PRINCIPAL ==========");
                System.out.println(" 1. Registrar Alumno");
                System.out.println(" 2. Registrar Docente");
                System.out.println(" 3. Registrar Auxiliar");
                System.out.println(" 4. Registrar Subdirector");
                System.out.println(" 5. Registrar Director");
                System.out.println(" 6. Listar TODOS los registrados");
                System.out.println(" 7. Buscar persona por DNI");
                System.out.println(" 8. Reporte por Tipo de Usuario");
                System.out.println(" 9. Método Cascada (Jerarquía Institucional)");
                System.out.println("10. Eliminar registro");
                System.out.println("11. Ver estadísticas generales");
                System.out.println(" 0. Salir");
                System.out.print(" Elija una opción: ");
            }

            private static int leerOpcionMenu(Scanner scanner) {
                try {
                    return Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    return -1; 
                }
            }

            private static void procesarOpcion(int opcion, Scanner scanner) {
                switch (opcion) {
                    case 1: registrarAlumno(scanner); break;
                    case 2: registrarDocente(scanner); break;
                    case 3: registrarAuxiliar(scanner); break;
                    case 4: registrarSubdirector(scanner); break;
                    case 5: registrarDirector(scanner); break;
                    case 6: listarPersonas(); break;
                    case 7: buscarPersona(scanner); break;
                    case 8: reportePorTipo(scanner); break;
                    case 9: metodoCascada(); break;
                    case 10: eliminarPersona(scanner); break;
                    case 11: mostrarEstadisticas(); break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        System.out.println("Total de registros procesados: " + listaPersonas.size());
                        break;
                    default:
                        System.out.println(" Opción inválida. Intente nuevamente.");
                }
            }


            private static String leerTexto(Scanner scanner, String mensaje) {
                while (true) {
                    System.out.print(mensaje);
                    String entrada = scanner.nextLine().trim();
                    if (!entrada.isEmpty()) return entrada;
                    System.out.println(" Input Error: Este campo no puede quedar vacío.");
                }
            }

            private static int leerEntero(Scanner scanner, String mensaje, int min, int max) {
                while (true) {
                    System.out.print(mensaje);
                    try {
                        int numero = Integer.parseInt(scanner.nextLine().trim());
                        if (numero >= min && numero <= max) return numero;
                        System.out.println(" Input Error: Rango permitido de " + min + " a " + max + ".");
                    } catch (NumberFormatException e) {
                        System.out.println(" Input Error: Debe ingresar un número entero válido.");
                    }
                }
            }

            private static String leerDniValidado(Scanner scanner) {
                while (true) {
                    System.out.print("DNI (8 dígitos): ");
                    String dni = scanner.nextLine().trim();
                    if (dni.length() != 8 || !dni.matches("\\d+")) {
                        System.out.println(" Input Error: El DNI debe tener exactamente 8 dígitos numéricos.");
                        continue;
                    }
                    boolean repetido = false;
                    for (Persona p : listaPersonas) {
                        if (p.getDni().equals(dni)) {
                            repetido = true;
                            break;
                        }
                    }
                    if (repetido) {
                        System.out.println(" Input Error: El DNI " + dni + " ya existe. Pruebe con otro.");
                    } else {
                        return dni;
                    }
                }
            }


            private static void registrarAlumno(Scanner scanner) {
                System.out.println("\n--- REGISTRO DE ALUMNO ---");
                try {
                    String dni = leerDniValidado(scanner);
                    String nombres = leerTexto(scanner, "Nombres: ");
                    String apellidos = leerTexto(scanner, "Apellidos: ");
                    int edad = leerEntero(scanner, "Edad (1 a 100): ", 1, 100);
                    String direccion = leerTexto(scanner, "Dirección: ");
                    String telefono = leerTexto(scanner, "Teléfono: ");
                    String codigo = leerTexto(scanner, "Código de Alumno: ");
                    String grado = leerTexto(scanner, "Grado: ");
                    String seccion = leerTexto(scanner, "Sección: ");

                    listaPersonas.add(new Alumno(dni, nombres, apellidos, edad, direccion, telefono, codigo, grado, seccion));
                    System.out.println(" ¡Alumno registrado exitosamente!");
                } catch (IllegalArgumentException e) {
                    System.out.println(" Error en las reglas de negocio: " + e.getMessage());
                }
            }

            private static void registrarDocente(Scanner scanner) {
                System.out.println("\n--- REGISTRO DE DOCENTE ---");
                try {
                    String dni = leerDniValidado(scanner);
                    String nombres = leerTexto(scanner, "Nombres: ");
                    String apellidos = leerTexto(scanner, "Apellidos: ");
                    int edad = leerEntero(scanner, "Edad (1 a 100): ", 1, 100);
                    String direccion = leerTexto(scanner, "Dirección: ");
                    String telefono = leerTexto(scanner, "Teléfono: ");
                    String especialidad = leerTexto(scanner, "Especialidad: ");
                    String curso = leerTexto(scanner, "Curso que dicta: ");

                    listaPersonas.add(new Docente(dni, nombres, apellidos, edad, direccion, telefono, especialidad, curso));
                    System.out.println("¡Docente registrado exitosamente!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error en las reglas de negocio: " + e.getMessage());
                }
            }

            private static void registrarAuxiliar(Scanner scanner) {
                System.out.println("\n--- REGISTRO DE AUXILIAR ---");
                try {
                    String dni = leerDniValidado(scanner);
                    String nombres = leerTexto(scanner, "Nombres: ");
                    String apellidos = leerTexto(scanner, "Apellidos: ");
                    int edad = leerEntero(scanner, "Edad (1 a 100): ", 1, 100);
                    String direccion = leerTexto(scanner, "Dirección: ");
                    String telefono = leerTexto(scanner, "Teléfono: ");
                    String areaResp = leerTexto(scanner, "Área Responsable: ");

                    listaPersonas.add(new Auxiliar(dni, nombres, apellidos, edad, direccion, telefono, areaResp));
                    System.out.println(" ¡Auxiliar registrado exitosamente!");
                } catch (IllegalArgumentException e) {
                    System.out.println(" Error en las reglas de negocio: " + e.getMessage());
                }
            }

            private static void registrarSubdirector(Scanner scanner) {
                System.out.println("\n--- REGISTRO DE SUBDIRECTOR ---");
                try {
                    String dni = leerDniValidado(scanner);
                    String nombres = leerTexto(scanner, "Nombres: ");
                    String apellidos = leerTexto(scanner, "Apellidos: ");
                    int edad = leerEntero(scanner, "Edad (1 a 100): ", 1, 100);
                    String direccion = leerTexto(scanner, "Dirección: ");
                    String telefono = leerTexto(scanner, "Teléfono: ");
                    String areaGestion = leerTexto(scanner, "Área de Gestión: ");

                    listaPersonas.add(new Subdirector(dni, nombres, apellidos, edad, direccion, telefono, areaGestion));
                    System.out.println(" ¡Subdirector registrado exitosamente!");
                } catch (IllegalArgumentException e) {
                    System.out.println(" Error en las reglas de negocio: " + e.getMessage());
                }
            }

            private static void registrarDirector(Scanner scanner) {
                System.out.println("\n--- REGISTRO DE DIRECTOR ---");
                try {
                    String dni = leerDniValidado(scanner);
                    String nombres = leerTexto(scanner, "Nombres: ");
                    String apellidos = leerTexto(scanner, "Apellidos: ");
                    int edad = leerEntero(scanner, "Edad (1 a 100): ", 1, 100);
                    String direccion = leerTexto(scanner, "Dirección: ");
                    String telefono = leerTexto(scanner, "Teléfono: ");
                    int añosExp = leerEntero(scanner, "Años de experiencia (0-60): ", 0, 60);

                    listaPersonas.add(new Director(dni, nombres, apellidos, edad, direccion, telefono, añosExp));
                    System.out.println(" ¡Director registrado exitosamente!");
                } catch (IllegalArgumentException e) {
                    System.out.println(" Error en las reglas de negocio: " + e.getMessage());
                }
            }


            private static void listarPersonas() {
                System.out.println("\n========== LISTADO COMPLETO DE REGISTROS ==========");
                imprimirTabla(listaPersonas);
            }

            private static void reportePorTipo(Scanner scanner) {
                if (listaPersonas.isEmpty()) {
                    System.out.println(" El sistema está vacío.");
                    return;
                }

                System.out.println("\n--- REPORTE POR TIPO ---");
                System.out.println("1. Solo Alumnos");
                System.out.println("2. Solo Docentes");
                System.out.println("3. Solo Auxiliares");
                System.out.println("4. Solo Subdirectores");
                System.out.println("5. Solo Directores");
                int tipoFiltro = leerEntero(scanner, " Seleccione el reporte a generar (1-5): ", 1, 5);

                List<Persona> filtrados = new ArrayList<>();
                for (Persona p : listaPersonas) {
                    if (tipoFiltro == 1 && p instanceof Alumno) filtrados.add(p);
                    else if (tipoFiltro == 2 && p instanceof Docente) filtrados.add(p);
                    else if (tipoFiltro == 3 && p instanceof Auxiliar) filtrados.add(p);
                    else if (tipoFiltro == 4 && p instanceof Subdirector) filtrados.add(p);
                    else if (tipoFiltro == 5 && p instanceof Director) filtrados.add(p);
                }

                System.out.println("\n========== RESULTADOS DEL REPORTE ==========");
                imprimirTabla(filtrados);
            }

            private static void metodoCascada() {
                if (listaPersonas.isEmpty()) {
                    System.out.println(" No hay datos para generar la cascada.");
                    return;
                }

                System.out.println("\n========== LISTADO EN CASCADA (JERARQUÍA INSTITUCIONAL) ==========");

                Class<?>[] jerarquia = {Director.class, Subdirector.class, Docente.class, Auxiliar.class, Alumno.class};
                String[] nombresJerarquia = {"ALTA DIRECCIÓN", "SUB-DIRECCIÓN", "PLANA DOCENTE", "PERSONAL AUXILIAR", "ESTUDIANTADO"};

                for (int i = 0; i < jerarquia.length; i++) {
                    boolean hayRegistros = false;
                    System.out.println("\n|--- 🔽 " + nombresJerarquia[i] + " 🔽 ---|");
                    System.out.printf("%-12s %-25s %-6s %-15s %-35s%n", "DNI", "Nombre Completo", "Edad", "Rol", "Detalles Específicos");
                    System.out.println("-------------------------------------------------------------------------------------------------");

                    for (Persona p : listaPersonas) {
                        if (jerarquia[i].isInstance(p)) {
                            System.out.println(p.toString());
                            hayRegistros = true;
                        }
                    }
                    if (!hayRegistros) {
                        System.out.println("    (No hay registros en este nivel de la cascada)");
                    }
                }
                System.out.println("=================================================================================================");
            }

            private static void buscarPersona(Scanner scanner) {
                String dni = leerTexto(scanner, "\n Ingrese DNI a buscar: ");
                Persona encontrada = null;

                for (Persona p : listaPersonas) {
                    if (p.getDni().equals(dni)) {
                        encontrada = p;
                        break;
                    }
                }

                if (encontrada != null) {
                    System.out.println("\n Registro Encontrado:");
                    List<Persona> temp = new ArrayList<>();
                    temp.add(encontrada);
                    imprimirTabla(temp);
                } else {
                    System.out.println(" No se encontró a ninguna persona con el DNI: " + dni);
                }
            }

            private static void eliminarPersona(Scanner scanner) {
                String dni = leerTexto(scanner, "\n Ingrese el DNI de la persona a eliminar: ");
                Persona objetivo = null;

                for (Persona p : listaPersonas) {
                    if (p.getDni().equals(dni)) {
                        objetivo = p;
                        break;
                    }
                }

                if (objetivo != null) {
                    System.out.println("Registro seleccionado: " + objetivo.getNombreCompleto() + " (" + objetivo.getRol() + ")");
                    String conf = leerTexto(scanner, "¿Confirmar eliminación? (S/N): ").toUpperCase();
                    if (conf.equals("S")) {
                        listaPersonas.remove(objetivo);
                        System.out.println(" Registro eliminado correctamente.");
                    } else {
                        System.out.println("Operación cancelada.");
                    }
                } else {
                    System.out.println(" No se encontró ningún registro con el DNI ingresado.");
                }
            }

            private static void imprimirTabla(List<Persona> lista) {
                if (lista.isEmpty()) {
                    System.out.println("No hay datos para mostrar.");
                    return;
                }
                System.out.printf("%-12s %-25s %-6s %-15s %-35s%n", "DNI", "Nombre Completo", "Edad", "Rol", "Detalles Específicos");
                System.out.println("-------------------------------------------------------------------------------------------------");
                for (Persona p : lista) {
                    System.out.println(p.toString());
                }
                System.out.println("-------------------------------------------------------------------------------------------------");
                System.out.println("Total en esta vista: " + lista.size());
            }

            private static void mostrarEstadisticas() {
                System.out.println("\n========== ESTADÍSTICAS GENERALES ==========");
                if (listaPersonas.isEmpty()) {
                    System.out.println("Sin datos para generar métricas.");
                    return;
                }

                int al = 0, doc = 0, aux = 0, sub = 0, dir = 0;
                double sumaEdad = 0;

                for (Persona p : listaPersonas) {
                    sumaEdad += p.getEdad();
                    if (p instanceof Alumno) al++;
                    else if (p instanceof Docente) doc++;
                    else if (p instanceof Auxiliar) aux++;
                    else if (p instanceof Subdirector) sub++;
                    else if (p instanceof Director) dir++;
                }

                System.out.println("Total de Integrantes : " + listaPersonas.size());
                System.out.printf("Promedio de Edad     : %.1f años%n", (sumaEdad / listaPersonas.size()));
                System.out.println("--------------------------------------------");
                System.out.println("Alumnos Matriculados : " + al);
                System.out.println("Docentes Activos     : " + doc);
                System.out.println("Auxiliares de Patio  : " + aux);
                System.out.println("Subdirectores        : " + sub);
                System.out.println("Directores           : " + dir);
                System.out.println("============================================");
            }
        }