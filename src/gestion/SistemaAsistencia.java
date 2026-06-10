package gestion;

import modelo.*;
import util.Archivos;
import util.Validador;

import java.time.LocalDate;
import java.util.ArrayList;

public class SistemaAsistencia {

    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Docente> docentes;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Curso> cursos;
    private ArrayList<Matricula> matriculas;
    private ArrayList<Asistencia> asistencias;

    private Usuario usuarioActual;

    //CONTADORES PARA ID'S UNICOS
    private int contEstudiante = 1;
    private int contDocente = 1;
    private int contCurso = 1;
    private int contMatricula = 1;
    private int contAsistencia = 1;
    private int contUsuario = 1;


    //INICIO
    public SistemaAsistencia() {
        //CARGAMOS LOS DATOS EN LOS ARRAYLIST
        try {
            estudiantes = GestorDatos.cargarEstudiantes();
            docentes = GestorDatos.cargarDocentes();
            usuarios = GestorDatos.cargarUsuarios();
            cursos = GestorDatos.cargarCursos();
            matriculas = GestorDatos.cargarMatriculas();
            asistencias = GestorDatos.cargarAsistencias();

            sincronizarContadores();
            
            if (usuarios.isEmpty()) {
                Usuario admin = new Usuario("USR001", "Admin", "Sistema", 0, "admin", "admin123", "ADMIN"); //CREACION DE USUARIO ADMIN POR DEFECTO SI NO EXISTE NINGUN USUARIO                               
                usuarios.add(admin);
                GestorDatos.guardarUsuarios(usuarios);
                contUsuario = 2;
                System.out.println("Usuario creado por defecto -> usuario: admin | contraseña: admin123");
            }
        } catch (Exception e) {
            System.out.println("ERROR al iniciar el sistema: " + e.getMessage());
            //INICIALIZAMOS LISTAS VACIAS PARA EVITAR NullPointerException
            if (estudiantes == null) estudiantes = new ArrayList<>();
            if (docentes == null) docentes = new ArrayList<>();
            if (usuarios == null) usuarios = new ArrayList<>();
            if (cursos == null) cursos = new ArrayList<>();
            if (matriculas == null) matriculas = new ArrayList<>();
            if (asistencias == null) asistencias = new ArrayList<>();
        }
    }
    
    //FUNCION PARA SINCRONIZAR LOS CONTADORES DEPENDIENDO DE LOS REGISTROS YA HECHOS
    private void sincronizarContadores() {
        try {
            for (Estudiante e : estudiantes) {
                int n = extraerNumero(e.getId(), "EST");
                if (n >= contEstudiante) contEstudiante = n + 1;
            }
            for (Docente d : docentes) {
                int n = extraerNumero(d.getId(), "DOC");
                if (n >= contDocente) contDocente = n + 1;
            }
            for (Usuario u : usuarios) {
                int n = extraerNumero(u.getId(), "USR");
                if (n >= contUsuario) contUsuario = n + 1;
            }
            for (Curso c : cursos) {
                int n = extraerNumero(c.getId(), "CUR");
                if (n >= contCurso) contCurso = n + 1;
            }
            for (Matricula m : matriculas) {
                int n = extraerNumero(m.getId(), "MAT");
                if (n >= contMatricula) contMatricula = n + 1;
            }
            for (Asistencia a : asistencias) {
                int n = extraerNumero(a.getId(), "AST");
                if (n >= contAsistencia) contAsistencia = n + 1;
            }
        } catch (Exception e) {
            System.out.println("ADVERTENCIA al sincronizar contadores: " + e.getMessage());
        }
    }
    
    //FUNCION PARA EXTRAER EL NUMERO D
    private int extraerNumero(String id, String prefijo) {
        try {
            return Integer.parseInt(id.replace(prefijo, ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    //FORMATO POR DEFECTO PARA CADA NUEVO ID
    private String nuevoIdEst() { return "EST" + String.format("%03d", contEstudiante++); }
    private String nuevoIdDoc() { return "DOC" + String.format("%03d", contDocente++); }
    private String nuevoIdUsr() { return "USR" + String.format("%03d", contUsuario++); }
    private String nuevoIdCur() { return "CUR" + String.format("%03d", contCurso++); }
    private String nuevoIdMat() { return "MAT" + String.format("%03d", contMatricula++); }
    private String nuevoIdAst() { return "AST" + String.format("%04d", contAsistencia++); }

    //SESIÓN
    public boolean iniciarSesion(String username, String password) {
        try {
            if (!Validador.noEstaVacio(username) || !Validador.noEstaVacio(password))
                return false;
            for (int i = 0; i < usuarios.size(); i++) {
                Usuario u = usuarios.get(i);
                if (u.getUsername().equals(username) && u.verificarPassword(password)) {
                    usuarioActual = u;
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println("ERROR al iniciar sesión: " + e.getMessage());
            return false;
        }
    }

    public void cerrarSesion() {
        usuarioActual = null;
    }

    public Usuario getUsuarioActual() { return usuarioActual; }
    public boolean esAdmin() { return usuarioActual != null && usuarioActual.esAdmin(); }

    //ESTUDIANTES
    public String registrarEstudiante(String nombre, String apellido, int dni, String telefono, String codigo, int grado, String seccion) {             
        try {
            if (!Validador.noEstaVacio(nombre) || !Validador.noEstaVacio(apellido))
                return "ERROR: Nombre y apellido son obligatorios.";
            if (!Validador.soloLetras(nombre))
                return "ERROR: El nombre solo debe contener letras y espacios.";
            if (!Validador.soloLetras(apellido))
                return "ERROR: El apellido solo debe contener letras y espacios.";
            if (!Validador.dniValido(dni))
                return "ERROR: DNI debe tener exactamente 8 dígitos.";
            if (!Validador.noEstaVacio(codigo))
                return "ERROR: El código de estudiante es obligatorio.";
            if (!Validador.gradoValido(grado))
                return "ERROR: El grado debe ser un número entre 1 y 6.";
            if (!Validador.noEstaVacio(seccion))
                return "ERROR: La sección es obligatoria.";

            for (int i = 0; i < estudiantes.size(); i++) {
                Estudiante e = estudiantes.get(i);
                if (e.getDni() == dni)
                    return "ERROR: Ya existe un estudiante con el DNI " + dni;
                if (e.getCodigo().equalsIgnoreCase(codigo))
                    return "ERROR: Ya existe un estudiante con el código " + codigo;
            }

            Estudiante nuevo = new Estudiante(nuevoIdEst(), nombre.trim(), apellido.trim(),
                                              dni, telefono.trim(), codigo.trim().toUpperCase(),
                                              grado, seccion.trim().toUpperCase());
            estudiantes.add(nuevo);
            GestorDatos.guardarEstudiantes(estudiantes);
            return "OK: Estudiante registrado. ID asignado: " + nuevo.getId();
        } catch (Exception e) {
            return "ERROR inesperado al registrar estudiante: " + e.getMessage();
        }
    }

    public String modificarEstudiante(String id, String nombre, String apellido, String telefono, int grado, String seccion) {                                  
        try {
            Estudiante est = buscarEstudiantePorId(id);
            if (est == null) return "ERROR: No se encontró un estudiante con ID " + id;
            if (!Validador.noEstaVacio(nombre) || !Validador.noEstaVacio(apellido))
                return "ERROR: Nombre y apellido son obligatorios.";
            if (!Validador.soloLetras(nombre))
                return "ERROR: El nombre solo debe contener letras y espacios.";
            if (!Validador.soloLetras(apellido))
                return "ERROR: El apellido solo debe contener letras y espacios.";
            if (!Validador.gradoValido(grado))
                return "ERROR: Grado inválido (debe ser entre 1 y 6).";
            if (!Validador.noEstaVacio(seccion))
                return "ERROR: La sección es obligatoria.";

            est.setNombre(nombre.trim());
            est.setApellido(apellido.trim());
            est.setTelefono(telefono.trim());
            est.setGrado(grado);
            est.setSeccion(seccion.trim().toUpperCase());
            GestorDatos.guardarEstudiantes(estudiantes);
            return "OK: Estudiante actualizado.";
        } catch (Exception e) {
            return "ERROR inesperado al modificar estudiante: " + e.getMessage();
        }
    }

    public String eliminarEstudiante(String id) {
        try {
            Estudiante est = buscarEstudiantePorId(id);
            if (est == null) return "ERROR: Estudiante no encontrado.";

            estudiantes.remove(est);

            ArrayList<Matricula> nuevasMat = new ArrayList<>();
            for (int i = 0; i < matriculas.size(); i++) {
                if (!matriculas.get(i).getIdEstudiante().equals(id))
                    nuevasMat.add(matriculas.get(i));
            }
            matriculas = nuevasMat;

            ArrayList<Asistencia> nuevasAst = new ArrayList<>();
            for (int i = 0; i < asistencias.size(); i++) {
                if (!asistencias.get(i).getIdEstudiante().equals(id))
                    nuevasAst.add(asistencias.get(i));
            }
            asistencias = nuevasAst;

            GestorDatos.guardarEstudiantes(estudiantes);
            GestorDatos.guardarMatriculas(matriculas);
            GestorDatos.guardarAsistencias(asistencias);
            return "OK: Estudiante y sus registros eliminados.";
        } catch (Exception e) {
            return "ERROR inesperado al eliminar estudiante: " + e.getMessage();
        }
    }

    public Estudiante buscarEstudiantePorId(String id) {
        try {
            for (int i = 0; i < estudiantes.size(); i++) {
                if (estudiantes.get(i).getId().equals(id)) return estudiantes.get(i);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public ArrayList<Estudiante> buscarEstudiantesPorTexto(String texto) {
        ArrayList<Estudiante> resultado = new ArrayList<>();
        try {
            if (!Validador.noEstaVacio(texto)) return resultado;
            String busqueda = texto.toLowerCase();
            for (int i = 0; i < estudiantes.size(); i++) {
                Estudiante e = estudiantes.get(i);
                if (e.getNombreCompleto().toLowerCase().contains(busqueda) || e.getCodigo().toLowerCase().contains(busqueda) || String.valueOf(e.getDni()).contains(busqueda)) {
                    resultado.add(e);
                }
            }
        } catch (Exception e) {
            System.out.println("ERROR al buscar estudiantes: " + e.getMessage());
        }
        return resultado;
    }

    public ArrayList<Estudiante> getEstudiantes() { return estudiantes; }

    //DOCENTES
    public String registrarDocente(String nombre, String apellido, int dni, String telefono, String codigo, String especialidad) {                     
        try {
            if (!Validador.noEstaVacio(nombre) || !Validador.noEstaVacio(apellido))
                return "ERROR: Nombre y apellido son obligatorios.";
            if (!Validador.soloLetras(nombre))
                return "ERROR: El nombre solo debe contener letras y espacios.";
            if (!Validador.soloLetras(apellido))
                return "ERROR: El apellido solo debe contener letras y espacios.";
            if (!Validador.dniValido(dni))
                return "ERROR: DNI debe tener 8 dígitos.";
            if (!Validador.noEstaVacio(codigo))
                return "ERROR: Código de docente obligatorio.";
            if (!Validador.noEstaVacio(especialidad))
                return "ERROR: La especialidad es obligatoria.";

            for (int i = 0; i < docentes.size(); i++) {
                Docente d = docentes.get(i);
                if (d.getDni() == dni)
                    return "ERROR: Ya existe un docente con el DNI " + dni;
                if (d.getCodigo().equalsIgnoreCase(codigo))
                    return "ERROR: Ya existe un docente con el código " + codigo;
            }

            Docente nuevo = new Docente(nuevoIdDoc(), nombre.trim(), apellido.trim(),
                                         dni, telefono.trim(), codigo.trim().toUpperCase(),
                                         especialidad.trim());
            docentes.add(nuevo);
            GestorDatos.guardarDocentes(docentes);
            return "OK: Docente registrado. ID asignado: " + nuevo.getId();
        } catch (Exception e) {
            return "ERROR inesperado al registrar docente: " + e.getMessage();
        }
    }

    public String modificarDocente(String id, String nombre, String apellido, String telefono, String especialidad) {                                   
        try {
            Docente doc = buscarDocentePorId(id);
            if (doc == null) return "ERROR: Docente no encontrado.";
            if (!Validador.noEstaVacio(nombre) || !Validador.noEstaVacio(apellido))
                return "ERROR: Nombre y apellido son obligatorios.";
            if (!Validador.soloLetras(nombre))
                return "ERROR: El nombre solo debe contener letras y espacios.";
            if (!Validador.soloLetras(apellido))
                return "ERROR: El apellido solo debe contener letras y espacios.";
            if (!Validador.noEstaVacio(especialidad))
                return "ERROR: La especialidad es obligatoria.";

            doc.setNombre(nombre.trim());
            doc.setApellido(apellido.trim());
            doc.setTelefono(telefono.trim());
            doc.setEspecialidad(especialidad.trim());
            GestorDatos.guardarDocentes(docentes);
            return "OK: Docente actualizado.";
        } catch (Exception e) {
            return "ERROR inesperado al modificar docente: " + e.getMessage();
        }
    }

    public String eliminarDocente(String id) {
        try {
            Docente doc = buscarDocentePorId(id);
            if (doc == null) return "ERROR: Docente no encontrado.";

            for (int i = 0; i < cursos.size(); i++) {
                if (cursos.get(i).getIdDocente().equals(id))
                    cursos.get(i).setIdDocente("SIN_ASIGNAR");
            }
            docentes.remove(doc);
            GestorDatos.guardarDocentes(docentes);
            GestorDatos.guardarCursos(cursos);
            return "OK: Docente eliminado.";
        } catch (Exception e) {
            return "ERROR inesperado al eliminar docente: " + e.getMessage();
        }
    }

    public Docente buscarDocentePorId(String id) {
        try {
            for (int i = 0; i < docentes.size(); i++) {
                if (docentes.get(i).getId().equals(id)) return docentes.get(i);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public ArrayList<Docente> getDocentes() { return docentes; }

    //USUARIOS
    public String registrarUsuario(String nombre, String apellido, int dni, String username, String password, String rol) {                                  
        try {
            if (!Validador.noEstaVacio(nombre) || !Validador.noEstaVacio(apellido))
                return "ERROR: Nombre y apellido son obligatorios.";
            if (!Validador.soloLetras(nombre))
                return "ERROR: El nombre solo debe contener letras y espacios.";
            if (!Validador.soloLetras(apellido))
                return "ERROR: El apellido solo debe contener letras y espacios.";
            if (!Validador.dniValido(dni))
                return "ERROR: DNI debe tener exactamente 8 dígitos.";
            if (!Validador.noEstaVacio(username))
                return "ERROR: Username obligatorio.";
            if (!Validador.passwordValida(password))
                return "ERROR: Contraseña muy corta (mínimo 4 caracteres).";
            if (!rol.equals("ADMIN") && !rol.equals("DOCENTE"))
                return "ERROR: Rol inválido. Use ADMIN o DOCENTE.";

            for (int i = 0; i < usuarios.size(); i++) {
                if (usuarios.get(i).getUsername().equals(username))
                    return "ERROR: El username '" + username + "' ya existe.";
            }

            Usuario nuevo = new Usuario(nuevoIdUsr(), nombre.trim(), apellido.trim(),
                                         dni, username.trim(), password, rol);
            usuarios.add(nuevo);
            GestorDatos.guardarUsuarios(usuarios);
            return "OK: Usuario creado. ID: " + nuevo.getId();
        } catch (Exception e) {
            return "ERROR inesperado al registrar usuario: " + e.getMessage();
        }
    }

    public String eliminarUsuario(String id) {
        try {
            if (!Validador.noEstaVacio(id))
                return "ERROR: ID de usuario inválido.";
            if (usuarioActual != null && usuarioActual.getId().equals(id))
                return "ERROR: No puedes eliminar tu propio usuario activo.";
            for (int i = 0; i < usuarios.size(); i++) {
                if (usuarios.get(i).getId().equals(id)) {
                    usuarios.remove(i);
                    GestorDatos.guardarUsuarios(usuarios);
                    return "OK: Usuario eliminado.";
                }
            }
            return "ERROR: Usuario no encontrado.";
        } catch (Exception e) {
            return "ERROR inesperado al eliminar usuario: " + e.getMessage();
        }
    }

    public ArrayList<Usuario> getUsuarios() { return usuarios; }

    //CURSOS
    public String registrarCurso(String codigo, String nombre, String idDocente, int grado, String seccion) {                                
        try {
            if (!Validador.noEstaVacio(codigo) || !Validador.noEstaVacio(nombre))
                return "ERROR: Código y nombre del curso son obligatorios.";
            if (!Validador.gradoValido(grado))
                return "ERROR: Grado inválido (1-6).";
            if (!Validador.noEstaVacio(seccion))
                return "ERROR: La sección es obligatoria.";

            for (int i = 0; i < cursos.size(); i++) {
                if (cursos.get(i).getCodigo().equalsIgnoreCase(codigo))
                    return "ERROR: Ya existe un curso con el código " + codigo;
            }

            if (!idDocente.equals("SIN_ASIGNAR") && buscarDocentePorId(idDocente) == null)
                return "ERROR: Docente con ID '" + idDocente + "' no encontrado.";

            Curso nuevo = new Curso(nuevoIdCur(), codigo.trim().toUpperCase(), nombre.trim(),
                                     idDocente, grado, seccion.trim().toUpperCase());
            cursos.add(nuevo);
            GestorDatos.guardarCursos(cursos);
            return "OK: Curso registrado. ID: " + nuevo.getId();
        } catch (Exception e) {
            return "ERROR inesperado al registrar curso: " + e.getMessage();
        }
    }

    public String eliminarCurso(String id) {
        try {
            if (!Validador.noEstaVacio(id))
                return "ERROR: ID de curso inválido.";
            for (int i = 0; i < cursos.size(); i++) {
                if (cursos.get(i).getId().equals(id)) {
                    cursos.remove(i);

                    ArrayList<Matricula> nuevasMat = new ArrayList<>();
                    for (int j = 0; j < matriculas.size(); j++) {
                        if (!matriculas.get(j).getIdCurso().equals(id))
                            nuevasMat.add(matriculas.get(j));
                    }
                    matriculas = nuevasMat;

                    ArrayList<Asistencia> nuevasAst = new ArrayList<>();
                    for (int j = 0; j < asistencias.size(); j++) {
                        if (!asistencias.get(j).getIdCurso().equals(id))
                            nuevasAst.add(asistencias.get(j));
                    }
                    asistencias = nuevasAst;

                    GestorDatos.guardarCursos(cursos);
                    GestorDatos.guardarMatriculas(matriculas);
                    GestorDatos.guardarAsistencias(asistencias);
                    return "OK: Curso eliminado.";
                }
            }
            return "ERROR: Curso no encontrado.";
        } catch (Exception e) {
            return "ERROR inesperado al eliminar curso: " + e.getMessage();
        }
    }

    public Curso buscarCursoPorId(String id) {
        try {
            for (int i = 0; i < cursos.size(); i++) {
                if (cursos.get(i).getId().equals(id)) return cursos.get(i);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public ArrayList<Curso> getCursos() { return cursos; }

    //MATRÍCULAS
    public String matricularEstudiante(String idEstudiante, String idCurso) {
        try {
            if (!Validador.noEstaVacio(idEstudiante) || !Validador.noEstaVacio(idCurso))
                return "ERROR: ID de estudiante e ID de curso son obligatorios.";
            if (buscarEstudiantePorId(idEstudiante) == null)
                return "ERROR: Estudiante no encontrado.";
            if (buscarCursoPorId(idCurso) == null)
                return "ERROR: Curso no encontrado.";

            for (int i = 0; i < matriculas.size(); i++) {
                Matricula m = matriculas.get(i);
                if (m.getIdEstudiante().equals(idEstudiante) && m.getIdCurso().equals(idCurso))
                    return "AVISO: El estudiante ya está matriculado en ese curso.";
            }

            Matricula nueva = new Matricula(nuevoIdMat(), idEstudiante, idCurso);
            matriculas.add(nueva);
            GestorDatos.guardarMatriculas(matriculas);
            return "OK: Matrícula registrada.";
        } catch (Exception e) {
            return "ERROR inesperado al matricular estudiante: " + e.getMessage();
        }
    }

    public String desmatricularEstudiante(String idEstudiante, String idCurso) {
        try {
            if (!Validador.noEstaVacio(idEstudiante) || !Validador.noEstaVacio(idCurso))
                return "ERROR: ID de estudiante e ID de curso son obligatorios.";
            for (int i = 0; i < matriculas.size(); i++) {
                Matricula m = matriculas.get(i);
                if (m.getIdEstudiante().equals(idEstudiante) && m.getIdCurso().equals(idCurso)) {
                    matriculas.remove(i);
                    GestorDatos.guardarMatriculas(matriculas);
                    return "OK: Estudiante desmatriculado.";
                }
            }
            return "ERROR: No se encontró esa matrícula.";
        } catch (Exception e) {
            return "ERROR inesperado al desmatricular: " + e.getMessage();
        }
    }

    public ArrayList<Estudiante> getEstudiantesDeCurso(String idCurso) {
        ArrayList<Estudiante> resultado = new ArrayList<>();
        try {
            for (int i = 0; i < matriculas.size(); i++) {
                if (matriculas.get(i).getIdCurso().equals(idCurso)) {
                    Estudiante e = buscarEstudiantePorId(matriculas.get(i).getIdEstudiante());
                    if (e != null) resultado.add(e);
                }
            }
        } catch (Exception e) {
            System.out.println("ERROR al obtener estudiantes del curso: " + e.getMessage());
        }
        return resultado;
    }

    public ArrayList<Curso> getCursosDeEstudiante(String idEstudiante) {
        ArrayList<Curso> resultado = new ArrayList<>();
        try {
            for (int i = 0; i < matriculas.size(); i++) {
                if (matriculas.get(i).getIdEstudiante().equals(idEstudiante)) {
                    Curso c = buscarCursoPorId(matriculas.get(i).getIdCurso());
                    if (c != null) resultado.add(c);
                }
            }
        } catch (Exception e) {
            System.out.println("ERROR al obtener cursos del estudiante: " + e.getMessage());
        }
        return resultado;
    }
    
    // ASISTENCIA
    public String registrarAsistencia(String idEstudiante, String idCurso, String estado, String observacion) {                                      
        try {
            if (!Validador.noEstaVacio(idEstudiante) || !Validador.noEstaVacio(idCurso))
                return "ERROR: ID de estudiante e ID de curso son obligatorios.";
            if (buscarEstudiantePorId(idEstudiante) == null)
                return "ERROR: Estudiante no encontrado.";
            if (buscarCursoPorId(idCurso) == null)
                return "ERROR: Curso no encontrado.";
            if (!Validador.noEstaVacio(estado))
                return "ERROR: El estado de asistencia es obligatorio.";
            if (!estado.equals(Asistencia.PRESENTE) && !estado.equals(Asistencia.TARDANZA)&& !estado.equals(Asistencia.FALTA))                   
                return "ERROR: Estado inválido. Use PRESENTE, TARDANZA o FALTA.";

            String hoy = LocalDate.now().toString();

            for (int i = 0; i < asistencias.size(); i++) {
                Asistencia a = asistencias.get(i);
                if (a.getIdEstudiante().equals(idEstudiante) && a.getIdCurso().equals(idCurso) && a.getFecha().equals(hoy)) {                                            
                    return "AVISO: Ya hay registro de asistencia para hoy. Use 'Modificar' si desea cambiarlo.";
                }
            }

            Asistencia nueva = new Asistencia(nuevoIdAst(), idEstudiante, idCurso, hoy, estado, observacion == null ? "" : observacion);
                                              
            asistencias.add(nueva);
            GestorDatos.guardarAsistencias(asistencias);
            return "OK: Asistencia registrada como " + estado + " para el " + hoy;
        } catch (Exception e) {
            return "ERROR inesperado al registrar asistencia: " + e.getMessage();
        }
    }

    public String modificarAsistencia(String idAsistencia, String nuevoEstado, String observacion) {
        try {
            if (!Validador.noEstaVacio(idAsistencia))
                return "ERROR: ID de asistencia inválido.";
            if (!Validador.noEstaVacio(nuevoEstado))
                return "ERROR: El nuevo estado es obligatorio.";
            if (!nuevoEstado.equals(Asistencia.PRESENTE) && !nuevoEstado.equals(Asistencia.TARDANZA)&& !nuevoEstado.equals(Asistencia.FALTA))             
                return "ERROR: Estado inválido. Use PRESENTE, TARDANZA o FALTA.";

            for (int i = 0; i < asistencias.size(); i++) {
                if (asistencias.get(i).getId().equals(idAsistencia)) {
                    asistencias.get(i).setEstado(nuevoEstado);
                    asistencias.get(i).setObservacion(observacion == null ? "" : observacion);
                    GestorDatos.guardarAsistencias(asistencias);
                    return "OK: Asistencia modificada.";
                }
            }
            return "ERROR: No se encontró el registro con ID " + idAsistencia;
        } catch (Exception e) {
            return "ERROR inesperado al modificar asistencia: " + e.getMessage();
        }
    }

    public ArrayList<Asistencia> getAsistenciasDeCursoEnFecha(String idCurso, String fecha) {
        ArrayList<Asistencia> resultado = new ArrayList<>();
        try {
            if (!Validador.noEstaVacio(idCurso) || !Validador.noEstaVacio(fecha))
                return resultado;
            for (int i = 0; i < asistencias.size(); i++) {
                Asistencia a = asistencias.get(i);
                if (a.getIdCurso().equals(idCurso) && a.getFecha().equals(fecha))
                    resultado.add(a);
            }
        } catch (Exception e) {
            System.out.println("ERROR al obtener asistencias: " + e.getMessage());
        }
        return resultado;
    }

    // ============================================================
    //  REPORTES
    // ============================================================
    public String generarReporteEstudiante(String idEstudiante, String idCurso) {
        try {
            Estudiante est = buscarEstudiantePorId(idEstudiante);
            Curso cur      = buscarCursoPorId(idCurso);
            if (est == null) return "ERROR: Estudiante no encontrado.";
            if (cur == null) return "ERROR: Curso no encontrado.";

            int presentes = 0, tardanzas = 0, faltas = 0;
            StringBuilder detalle = new StringBuilder();

            for (int i = 0; i < asistencias.size(); i++) {
                Asistencia a = asistencias.get(i);
                if (a.getIdEstudiante().equals(idEstudiante) && a.getIdCurso().equals(idCurso)) {
                    if (a.getEstado().equals(Asistencia.PRESENTE))       presentes++;
                    else if (a.getEstado().equals(Asistencia.TARDANZA))  tardanzas++;
                    else if (a.getEstado().equals(Asistencia.FALTA))     faltas++;

                    detalle.append(String.format("  %-12s %-10s %s%n",
                            a.getFecha(), a.getEstado(), a.getObservacion()));
                }
            }

            int total = presentes + tardanzas + faltas;
            double porcentaje = total > 0 ? (double)(presentes + tardanzas) / total * 100 : 0;

            StringBuilder reporte = new StringBuilder();
            reporte.append("================================================\n");
            reporte.append("           REPORTE DE ASISTENCIA               \n");
            reporte.append("================================================\n");
            reporte.append("Estudiante : ").append(est.getNombreCompleto()).append("\n");
            reporte.append("DNI        : ").append(est.getDni()).append("\n");
            reporte.append("Curso      : ").append(cur.getNombre()).append(" (").append(cur.getCodigo()).append(")\n");
            reporte.append("------------------------------------------------\n");
            reporte.append(String.format("  %-12s %-10s %s%n", "FECHA", "ESTADO", "OBSERVACION"));
            reporte.append("------------------------------------------------\n");
            reporte.append(detalle);
            reporte.append("------------------------------------------------\n");
            reporte.append(String.format("Presentes: %d | Tardanzas: %d | Faltas: %d | Total: %d%n",
                    presentes, tardanzas, faltas, total));
            reporte.append(String.format("Porcentaje de asistencia: %.1f%%%n", porcentaje));
            reporte.append("================================================\n");

            return reporte.toString();
        } catch (Exception e) {
            return "ERROR inesperado al generar reporte: " + e.getMessage();
        }
    }

    public String generarReporteCurso(String idCurso) {
        try {
            Curso cur = buscarCursoPorId(idCurso);
            if (cur == null) return "ERROR: Curso no encontrado.";

            ArrayList<Estudiante> matriculados = getEstudiantesDeCurso(idCurso);
            if (matriculados.isEmpty()) return "No hay estudiantes matriculados en ese curso.";

            StringBuilder reporte = new StringBuilder();
            reporte.append("================================================\n");
            reporte.append("       REPORTE GENERAL DEL CURSO                \n");
            reporte.append("================================================\n");
            reporte.append("Curso: ").append(cur.getNombre()).append(" (").append(cur.getCodigo()).append(")\n");
            reporte.append("Grado: ").append(cur.getGrado()).append("° ").append(cur.getSeccion()).append("\n");
            reporte.append("------------------------------------------------\n");
            reporte.append(String.format("%-25s %-8s %-8s %-8s %-8s%n",
                    "ESTUDIANTE", "PRES.", "TARD.", "FALT.", "%ASIST."));
            reporte.append("------------------------------------------------\n");

            for (int i = 0; i < matriculados.size(); i++) {
                Estudiante est = matriculados.get(i);
                int pres = 0, tard = 0, falt = 0;

                for (int j = 0; j < asistencias.size(); j++) {
                    Asistencia a = asistencias.get(j);
                    if (a.getIdEstudiante().equals(est.getId()) && a.getIdCurso().equals(idCurso)) {
                        if (a.getEstado().equals(Asistencia.PRESENTE))      pres++;
                        else if (a.getEstado().equals(Asistencia.TARDANZA)) tard++;
                        else if (a.getEstado().equals(Asistencia.FALTA))    falt++;
                    }
                }

                int total = pres + tard + falt;
                double pct = total > 0 ? (double)(pres + tard) / total * 100 : 0;

                reporte.append(String.format("%-25s %-8d %-8d %-8d %.1f%%%n",
                        est.getNombreCompleto(), pres, tard, falt, pct));
            }

            reporte.append("================================================\n");
            return reporte.toString();
        } catch (Exception e) {
            return "ERROR inesperado al generar reporte del curso: " + e.getMessage();
        }
    }

    public void exportarReporte(String nombreArchivo, String contenidoReporte) {
        try {
            if (!Validador.noEstaVacio(nombreArchivo) || !Validador.noEstaVacio(contenidoReporte)) {
                System.out.println("ERROR: Nombre de archivo o contenido inválido.");
                return;
            }
            Archivos.exportarReporte(nombreArchivo, contenidoReporte);
        } catch (Exception e) {
            System.out.println("ERROR al exportar reporte: " + e.getMessage());
        }
    }
}
