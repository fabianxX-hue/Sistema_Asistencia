import gestion.SistemaAsistencia;
import modelo.*;
import util.Validador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static SistemaAsistencia sistema = new SistemaAsistencia();
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("  SISTEMA DE GESTION DE ASISTENCIA ESCOLAR  ");
        System.out.println("==============================================");
        menuLogin();
    }

    //  LOGIN
    static void menuLogin() {
        while (true) {
            System.out.println("\n--- Inicio de Sesion ---");
            System.out.print("Usuario   : ");
            String user = sc.nextLine().trim();
            System.out.print("Contraseña: ");
            String pass = sc.nextLine().trim();

            if (sistema.iniciarSesion(user, pass)) {
                System.out.println("\nBienvenido, " + sistema.getUsuarioActual().getNombreCompleto() + " [" + sistema.getUsuarioActual().getRol() + "]");                             
                menuPrincipal();
            } else {
                System.out.println("Usuario o contraseña incorrectos.");
                System.out.print("¿Desea salir del sistema? (s/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                    System.out.println("Hasta luego.");
                    return;
                }
            }
        }
    }

    //  MENÚ PRINCIPAL
    static void menuPrincipal() {
        while (true) {
            System.out.println("\n========= MENU PRINCIPAL =========");
            System.out.println("1. Estudiantes");
            System.out.println("2. Docentes");
            System.out.println("3. Cursos y Matrículas");
            System.out.println("4. Registrar Asistencia");
            System.out.println("5. Reportes");
            if (sistema.esAdmin()) {
                System.out.println("6. Usuarios del sistema");
            }
            System.out.println("0. Cerrar sesión");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) menuEstudiantes();
            else if (op.equals("2")) menuDocentes();
            else if (op.equals("3")) menuCursos();
            else if (op.equals("4")) menuAsistencia();
            else if (op.equals("5")) menuReportes();
            else if (op.equals("6") && sistema.esAdmin()) menuUsuarios();
            else if (op.equals("0")) { sistema.cerrarSesion(); return; }
            else System.out.println("Opción no válida.");
        }
    }

    //  ESTUDIANTES
    static void menuEstudiantes() {
        while (true) {
            System.out.println("\n--- ESTUDIANTES ---");
            System.out.println("1. Registrar");
            System.out.println("2. Buscar");
            System.out.println("3. Listar todos");
            System.out.println("4. Modificar");
            System.out.println("5. Eliminar");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) registrarEstudiante();
            else if (op.equals("2")) buscarEstudiante();
            else if (op.equals("3")) listarEstudiantes();
            else if (op.equals("4")) modificarEstudiante();
            else if (op.equals("5")) eliminarEstudiante();
            else if (op.equals("0")) return;
            else System.out.println("Opción no válida.");
        }
    }

    static void registrarEstudiante() {
        System.out.println("\n-- Registrar Estudiante --");
        String nombre = pedirNombre("Nombre");
        String apellido = pedirNombre("Apellido");
        int dni = pedirDni();
        String tel = pedirTelefono();
        String codigo = pedirTextoObligatorio("Código de estudiante");
        int grado = pedirGrado();
        String seccion = pedirTextoObligatorio("Sección (ej: A, B)");

        System.out.println(sistema.registrarEstudiante(nombre, apellido, dni, tel, codigo, grado, seccion));
    }

    static void buscarEstudiante() {
        System.out.print("Buscar (nombre, código o DNI): ");
        String texto = sc.nextLine().trim();
        ArrayList<Estudiante> lista = sistema.buscarEstudiantesPorTexto(texto);
        if (lista.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            System.out.println("Resultados (" + lista.size() + "):");
            for (int i = 0; i < lista.size(); i++) {
                System.out.println("  " + lista.get(i));
            }
        }
    }

    static void listarEstudiantes() {
        ArrayList<Estudiante> lista = sistema.getEstudiantes();
        if (lista.isEmpty()) { System.out.println("No hay estudiantes."); return; }
        System.out.println("\n-- Lista de Estudiantes (" + lista.size() + ") --");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("  " + lista.get(i));
        }
    }

    static void modificarEstudiante() {
        System.out.print("ID del estudiante: ");
        String id = sc.nextLine().trim();
        Estudiante est = sistema.buscarEstudiantePorId(id);
        if (est == null) { System.out.println("Estudiante no encontrado."); return; }

        System.out.println("Datos actuales: " + est);

        String nombre = pedirNombreOpcional("Nuevo nombre", est.getNombre());
        String apellido = pedirNombreOpcional("Nuevo apellido", est.getApellido());
        String tel = pedirTelefonoOpcional(est.getTelefono());
        int grado = pedirGradoOpcional(est.getGrado());
        String seccion = pedirTextoOpcional("Nueva sección", est.getSeccion());

        System.out.println(sistema.modificarEstudiante(id, nombre, apellido, tel, grado, seccion));
    }

    static void eliminarEstudiante() {
        System.out.print("ID del estudiante a eliminar: ");
        String id = sc.nextLine().trim();
        Estudiante est = sistema.buscarEstudiantePorId(id);
        if (est == null) { System.out.println("Estudiante no encontrado."); return; }
        System.out.println("Va a eliminar: " + est);
        System.out.print("¿Confirmar eliminación? (s/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("s"))
            System.out.println(sistema.eliminarEstudiante(id));
        else System.out.println("Cancelado.");
    }

    //  DOCENTES
    static void menuDocentes() {
        while (true) {
            System.out.println("\n--- DOCENTES ---");
            System.out.println("1. Registrar");
            System.out.println("2. Listar");
            System.out.println("3. Modificar");
            System.out.println("4. Eliminar");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) {
                String nombre = pedirNombre("Nombre");
                String apellido = pedirNombre("Apellido");
                int dni = pedirDni();
                String tel = pedirTelefono();
                String codigo = pedirTextoObligatorio("Código de docente");
                String especialidad = pedirTextoObligatorio("Especialidad");
                System.out.println(sistema.registrarDocente(nombre, apellido, dni, tel, codigo, especialidad));

            } else if (op.equals("2")) {
                ArrayList<Docente> lista = sistema.getDocentes();
                if (lista.isEmpty()) System.out.println("Sin docentes registrados.");
                else for (int i = 0; i < lista.size(); i++) System.out.println("  " + lista.get(i));

            } else if (op.equals("3")) {
                System.out.print("ID del docente: ");
                String id = sc.nextLine().trim();
                Docente doc = sistema.buscarDocentePorId(id);
                if (doc == null) { System.out.println("Docente no encontrado."); continue; }
                System.out.println("Datos actuales: " + doc);
                String nombre = pedirNombreOpcional("Nuevo nombre", doc.getNombre());
                String apellido = pedirNombreOpcional("Nuevo apellido", doc.getApellido());
                String tel = pedirTelefonoOpcional(doc.getTelefono());
                String especialidad = pedirTextoOpcional("Nueva especialidad", doc.getEspecialidad());
                System.out.println(sistema.modificarDocente(id, nombre, apellido, tel, especialidad));

            } else if (op.equals("4")) {
                System.out.print("ID del docente: ");
                String id = sc.nextLine().trim();
                System.out.print("¿Confirmar eliminación? (s/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("s"))
                    System.out.println(sistema.eliminarDocente(id));

            } else if (op.equals("0")) return;
            else System.out.println("Opción no válida.");
        }
    }

    //  CURSOS Y MATRÍCULAS
    static void menuCursos() {
        while (true) {
            System.out.println("\n--- CURSOS Y MATRICULAS ---");
            System.out.println("1. Registrar curso");
            System.out.println("2. Listar cursos");
            System.out.println("3. Eliminar curso");
            System.out.println("4. Matricular estudiante");
            System.out.println("5. Desmatricular estudiante");
            System.out.println("6. Ver estudiantes de un curso");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) {
                String codigo = pedirTextoObligatorio("Código del curso");
                String nombre = pedirTextoObligatorio("Nombre del curso");
                System.out.print("ID del docente (o SIN_ASIGNAR): ");
                String idDoc = sc.nextLine().trim();
                if (idDoc.isEmpty()) idDoc = "SIN_ASIGNAR";
                int grado = pedirGrado();
                String seccion = pedirTextoObligatorio("Sección");
                System.out.println(sistema.registrarCurso(codigo, nombre, idDoc, grado, seccion));

            } else if (op.equals("2")) {
                ArrayList<Curso> lista = sistema.getCursos();
                if (lista.isEmpty()) System.out.println("Sin cursos registrados.");
                else for (int i = 0; i < lista.size(); i++){
                    System.out.println("  " + lista.get(i));
                }

            } else if (op.equals("3")) {
                System.out.print("ID del curso: ");
                String id = sc.nextLine().trim();
                System.out.print("¿Confirmar eliminación? (s/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("s"))
                    System.out.println(sistema.eliminarCurso(id));

            } else if (op.equals("4")) {
                System.out.print("ID del estudiante: "); String idE = sc.nextLine().trim();
                System.out.print("ID del curso     : "); String idC = sc.nextLine().trim();
                System.out.println(sistema.matricularEstudiante(idE, idC));

            } else if (op.equals("5")) {
                System.out.print("ID del estudiante: "); String idE = sc.nextLine().trim();
                System.out.print("ID del curso     : "); String idC = sc.nextLine().trim();
                System.out.println(sistema.desmatricularEstudiante(idE, idC));

            } else if (op.equals("6")) {
                System.out.print("ID del curso: ");
                String idC = sc.nextLine().trim();
                ArrayList<Estudiante> lista = sistema.getEstudiantesDeCurso(idC);
                System.out.println("Estudiantes matriculados (" + lista.size() + "):");
                for (int i = 0; i < lista.size(); i++) {
                    System.out.println("  " + lista.get(i));
                }

            } else if (op.equals("0")) return;
            else System.out.println("Opción no válida.");
        }
    }

    //  ASISTENCIA
    static void menuAsistencia() {
        while (true) {
            System.out.println("\n--- ASISTENCIA ---");
            System.out.println("Fecha de hoy: " + LocalDate.now());
            System.out.println("1. Registrar asistencia (un estudiante)");
            System.out.println("2. Pasar lista (todo el curso)");
            System.out.println("3. Modificar asistencia existente");
            System.out.println("4. Ver asistencias de un curso en una fecha");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) {
                System.out.print("ID del estudiante: "); String idE = sc.nextLine().trim();
                System.out.print("ID del curso     : "); String idC = sc.nextLine().trim();
                String estado = pedirEstado();
                System.out.print("Observación (opcional, Enter para omitir): ");
                String obs = sc.nextLine().trim();
                System.out.println(sistema.registrarAsistencia(idE, idC, estado, obs));

            } else if (op.equals("2")) {
                System.out.print("ID del curso: ");
                String idC = sc.nextLine().trim();
                ArrayList<Estudiante> lista = sistema.getEstudiantesDeCurso(idC);
                if (lista.isEmpty()) { System.out.println("Sin estudiantes en ese curso."); continue; }
                System.out.println("Pasando lista — " + lista.size() + " estudiantes.");
                for (int i = 0; i < lista.size(); i++) {
                    Estudiante est = lista.get(i);
                    System.out.print(est.getNombreCompleto() + " -> ");
                    String estado = pedirEstado();
                    System.out.println("  " + sistema.registrarAsistencia(est.getId(), idC, estado, ""));
                }

            } else if (op.equals("3")) {
                System.out.print("ID del registro de asistencia (ej: AST0001): ");
                String idA = sc.nextLine().trim();
                String estado = pedirEstado();
                System.out.print("Nueva observación (opcional): "); String obs = sc.nextLine().trim();
                System.out.println(sistema.modificarAsistencia(idA, estado, obs));

            } else if (op.equals("4")) {
                System.out.print("ID del curso: "); String idC = sc.nextLine().trim();
                System.out.print("Fecha (yyyy-MM-dd, Enter = hoy): "); String f = sc.nextLine().trim();
                if (f.isEmpty()) f = LocalDate.now().toString();
                ArrayList<Asistencia> lista = sistema.getAsistenciasDeCursoEnFecha(idC, f);
                System.out.println("Asistencias del " + f + " (" + lista.size() + "):");
                for (int i = 0; i < lista.size(); i++) System.out.println("  " + lista.get(i));

            } else if (op.equals("0")) return;
            else System.out.println("Opción no válida.");
        }
    }
    
    //  REPORTES
    static void menuReportes() {
        while (true) {
            System.out.println("\n--- REPORTES ---");
            System.out.println("1. Reporte de un estudiante en un curso");
            System.out.println("2. Reporte general de un curso");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) {
                System.out.print("ID del estudiante: "); String idE = sc.nextLine().trim();
                System.out.print("ID del curso     : "); String idC = sc.nextLine().trim();
                String reporte = sistema.generarReporteEstudiante(idE, idC);
                System.out.println(reporte);
                System.out.print("¿Exportar a .txt? (s/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("s"))
                    sistema.exportarReporte("reporte_" + idE + "_" + idC + ".txt", reporte);

            } else if (op.equals("2")) {
                System.out.print("ID del curso: "); String idC = sc.nextLine().trim();
                String reporte = sistema.generarReporteCurso(idC);
                System.out.println(reporte);
                System.out.print("¿Exportar a .txt? (s/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("s"))
                    sistema.exportarReporte("reporte_curso_" + idC + ".txt", reporte);

            } else if (op.equals("0")) return;
            else System.out.println("Opción no válida.");
        }
    }

    //  USUARIOS
    static void menuUsuarios() {
        while (true) {
            System.out.println("\n--- USUARIOS ---");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Listar usuarios");
            System.out.println("3. Eliminar usuario");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            if (op.equals("1")) {
                String nombre = pedirNombre("Nombre");
                String apellido = pedirNombre("Apellido");
                int dni = pedirDni();
                String username = pedirTextoObligatorio("Username");
                String password = pedirPassword();
                String rol = pedirRol();
                System.out.println(sistema.registrarUsuario(nombre, apellido, dni, username, password, rol));

            } else if (op.equals("2")) {
                ArrayList<Usuario> lista = sistema.getUsuarios();
                if (lista.isEmpty()) System.out.println("Sin usuarios.");
                else for (int i = 0; i < lista.size(); i++) System.out.println("  " + lista.get(i));

            } else if (op.equals("3")) {
                System.out.print("ID del usuario: ");
                String id = sc.nextLine().trim();
                System.out.print("¿Confirmar eliminación? (s/n): ");
                if (sc.nextLine().trim().equalsIgnoreCase("s"))
                    System.out.println(sistema.eliminarUsuario(id));

            } else if (op.equals("0")) return;
            else System.out.println("Opción no válida.");
        }
    }

    // --- VALIDACIONES PARA LOS DATOS --- 

    // Nombre o apellido: solo letras y espacios, no vacío
    static String pedirNombre(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            String valor = sc.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("  Error: el campo no puede estar vacío.");
            } else if (!Validador.soloLetras(valor)) {
                System.out.println("  Error: solo se permiten letras y espacios.");
            } else {
                return valor;
            }
        }
    }

    // Texto libre obligatorio: no vacío, sin carácter "|"
    static String pedirTextoObligatorio(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            String valor = sc.nextLine().trim();
            if (valor.isEmpty()) {
                System.out.println("  Error: el campo no puede estar vacío.");
            } else if (valor.contains("|")) {
                System.out.println("  Error: no se puede usar el carácter '|'.");
            } else {
                return valor;
            }
        }
    }

    // DNI: exactamente 8 dígitos numéricos, sin letras, sin negativos
    static int pedirDni() {
        while (true) {
            System.out.print("DNI (8 dígitos): ");
            String entrada = sc.nextLine().trim();

            // Primero verificamos que sea un número entero
            if (!Validador.esEntero(entrada)) {
                System.out.println("  Error: el DNI debe ser numérico (sin letras ni símbolos).");
                continue;
            }

            int valor = Integer.parseInt(entrada);

            if (valor < 0) {
                System.out.println("  Error: el DNI no puede ser negativo.");
            } else if (!Validador.dniValido(valor)) {
                System.out.println("  Error: el DNI debe tener exactamente 8 dígitos.");
            } else {
                return valor;
            }
        }
    }

    // Teléfono: 9 dígitos, empieza en 9 (celular peruano)
    static String pedirTelefono() {
        while (true) {
            System.out.print("Teléfono (9 dígitos, empieza en 9): ");
            String valor = sc.nextLine().trim();
            if (!Validador.telefonoValido(valor)) {
                System.out.println("  Error: debe tener 9 dígitos y empezar con 9 (ej: 987654321).");
            } else {
                return valor;
            }
        }
    }

    // Grado: número entre 1 y 6
    static int pedirGrado() {
        while (true) {
            System.out.print("Grado (1-6): ");
            String entrada = sc.nextLine().trim();

            if (!Validador.esEntero(entrada)) {
                System.out.println("  Error: el grado debe ser un número.");
                continue;
            }

            int valor = Integer.parseInt(entrada);

            if (valor < 0) {
                System.out.println("  Error: el grado no puede ser negativo.");
            } else if (!Validador.gradoValido(valor)) {
                System.out.println("  Error: el grado debe estar entre 1 y 6.");
            } else {
                return valor;
            }
        }
    }

    // Estado de asistencia: solo 1, 2 o 3
    static String pedirEstado() {
        while (true) {
            System.out.print("Estado (1=PRESENTE / 2=TARDANZA / 3=FALTA): ");
            String op = sc.nextLine().trim();
            if (op.equals("1")) return Asistencia.PRESENTE;
            if (op.equals("2")) return Asistencia.TARDANZA;
            if (op.equals("3")) return Asistencia.FALTA;
            System.out.println("  Error: ingrese 1, 2 o 3.");
        }
    }

    // Contraseña: mínimo 4 caracteres
    static String pedirPassword() {
        while (true) {
            System.out.print("Contraseña (mínimo 4 caracteres): ");
            String valor = sc.nextLine().trim();
            if (!Validador.passwordValida(valor)) {
                System.out.println("  Error: la contraseña debe tener al menos 4 caracteres.");
            } else {
                return valor;
            }
        }
    }

    // Rol: solo ADMIN o DOCENTE
    static String pedirRol() {
        while (true) {
            System.out.print("Rol (ADMIN / DOCENTE): ");
            String valor = sc.nextLine().trim().toUpperCase();
            if (valor.equals("ADMIN") || valor.equals("DOCENTE")) {
                return valor;
            }
            System.out.println("  Error: ingrese ADMIN o DOCENTE.");
        }
    }

    //---- VERSIONES OPCIONALES (SI EL USUARIO NO DESEA MODIFICAR CIERTO DATO) ----

    static String pedirNombreOpcional(String etiqueta, String actual) {
        while (true) {
            System.out.print(etiqueta + " (Enter = mantener '" + actual + "'): ");
            String valor = sc.nextLine().trim();
            if (valor.isEmpty()) return actual;    
            if (!Validador.soloLetras(valor)) {
                System.out.println("  Error: solo se permiten letras y espacios.");
            } else {
                return valor;
            }
        }
    }

    static String pedirTextoOpcional(String etiqueta, String actual) {
        while (true) {
            System.out.print(etiqueta + " (Enter = mantener '" + actual + "'): ");
            String valor = sc.nextLine().trim();
            if (valor.isEmpty()) return actual;
            if (valor.contains("|")) {
                System.out.println("  Error: no se puede usar el carácter '|'.");
            } else {
                return valor;
            }
        }
    }

    static String pedirTelefonoOpcional(String actual) {
        while (true) {
            System.out.print("Nuevo teléfono (Enter = mantener '" + actual + "'): ");
            String valor = sc.nextLine().trim();
            if (valor.isEmpty()) return actual;
            if (!Validador.telefonoValido(valor)) {
                System.out.println("  Error: debe tener 9 dígitos y empezar con 9.");
            } else {
                return valor;
            }
        }
    }

    static int pedirGradoOpcional(int actual) {
        while (true) {
            System.out.print("Nuevo grado (Enter = mantener '" + actual + "'): ");
            String entrada = sc.nextLine().trim();
            if (entrada.isEmpty()) return actual;
            if (!Validador.esEntero(entrada)) {
                System.out.println("  Error: el grado debe ser un número.");
                continue;
            }
            int valor = Integer.parseInt(entrada);
            if (valor < 0) {
                System.out.println("  Error: el grado no puede ser negativo.");
            } else if (!Validador.gradoValido(valor)) {
                System.out.println("  Error: el grado debe estar entre 1 y 6.");
            } else {
                return valor;
            }
        }
    }
}
