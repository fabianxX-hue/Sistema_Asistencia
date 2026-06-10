package gestion;

import modelo.*;
import util.Archivos;

import java.util.ArrayList;

//GESTOR PARA GUARDAR Y CARGAR LOS DATOS
//GUARDAR: TOMA LA LISTA DE OBJETOS -> CONVIERTE CADA UNO CON aLinea() -> ESCRIBE EL .txt
//CARGAR: LEE LAS LINEAS DEL .txt -> CONVIERTE CADA UNA CON desdeLinea() -> DEVUELVE LA LISTA DE OBJETOS
public class GestorDatos {

    //ESTUDIANTES
    public static ArrayList<Estudiante> cargarEstudiantes() {   //CARGAR
        ArrayList<Estudiante> lista = new ArrayList<>();
        ArrayList<String> lineas = Archivos.leerLineas("estudiantes.txt");  //FUNCION PARA LEER EL ARCHIVO "estudiantes.txt" Y GUARDARLOS EN UN ARRAYLIST
        for (String linea : lineas) {
            try {
                lista.add(Estudiante.desdeLinea(linea));
            } catch (Exception e) {
                System.out.println("Línea inválida en estudiantes.txt: " + linea);
            }
        }
        return lista;
    }
    
    public static void guardarEstudiantes(ArrayList<Estudiante> lista) {    //GUARDAR
        ArrayList<String> lineas = new ArrayList<>();
        for (Estudiante e : lista) {
            lineas.add(e.aLinea());
        }
        Archivos.escribirLineas("estudiantes.txt", lineas); //FUNCION PARA GUARDAR LAS LOS ESTUDIANTES CONVERTIDOS CON aLinea() EN UN .txt
    }

    //DOCENTES
    public static ArrayList<Docente> cargarDocentes() { //CARGAR
        ArrayList<Docente> lista = new ArrayList<>();
        ArrayList<String> lineas = Archivos.leerLineas("docentes.txt"); //FUNCION PARA LEER EL ARCHIVO "docentes.txt" Y GUARDARLOS EN UN ARRAYLIST
        for (String linea : lineas) {
            try {
                lista.add(Docente.desdeLinea(linea));
            } catch (Exception e) {
                System.out.println("Línea inválida en docentes.txt: " + linea);
            }
        }
        return lista;
    }

    public static void guardarDocentes(ArrayList<Docente> lista) {  //GUARDAR
        ArrayList<String> lineas = new ArrayList<>();
        for (Docente d : lista) {
            lineas.add(d.aLinea());
        }
        Archivos.escribirLineas("docentes.txt", lineas);    //FUNCION PARA GUARDAR LOS DOCENTES CONVERTIDOS CON aLinea() EN UN .txt
    }

    //USUARIOS
    public static ArrayList<Usuario> cargarUsuarios() { //CARGAR
        ArrayList<Usuario> lista = new ArrayList<>();
        ArrayList<String> lineas = Archivos.leerLineas("usuarios.txt"); //FUNCION PARA LEER EL ARCHIVO "usuarios.txt" Y GUARDARLOS EN UN ARRAYLIST
        for (String linea : lineas) {
            try {
                lista.add(Usuario.desdeLinea(linea));
            } catch (Exception e) {
                System.out.println("Línea inválida en usuarios.txt: " + linea);
            }
        }
        return lista;
    }

    public static void guardarUsuarios(ArrayList<Usuario> lista) {  //CARGAR
        ArrayList<String> lineas = new ArrayList<>();
        for (Usuario u : lista) {
            lineas.add(u.aLinea());
        }
        Archivos.escribirLineas("usuarios.txt", lineas);    //FUNCION PARA GUARDAR LOS USUARIOS CONVERTIDOS CON aLinea() EN UN .txt
    }
    
    //  CURSOS
    public static ArrayList<Curso> cargarCursos() { //CARGAR
        ArrayList<Curso> lista = new ArrayList<>();
        ArrayList<String> lineas = Archivos.leerLineas("cursos.txt");   //FUNCION PARA LEER EL ARCHIVO "cursos.txt" Y GUARDARLOS EN UN ARRAYLIST
        for (String linea : lineas) {
            try {
                lista.add(Curso.desdeLinea(linea));
            } catch (Exception e) {
                System.out.println("Línea inválida en cursos.txt: " + linea);
            }
        }
        return lista;
    }

    public static void guardarCursos(ArrayList<Curso> lista) {  //CARGAR
        ArrayList<String> lineas = new ArrayList<>();
        for (Curso c : lista) {
            lineas.add(c.aLinea());
        }
        Archivos.escribirLineas("cursos.txt", lineas);  //FUNCION PARA GUARDAR LOS CURSOS CONVERTIDOS CON aLinea() EN UN .txt
    }

    //  MATRICULAS
    public static ArrayList<Matricula> cargarMatriculas() { //CARGAR
        ArrayList<Matricula> lista = new ArrayList<>();
        ArrayList<String> lineas = Archivos.leerLineas("matriculas.txt");   //FUNCION PARA LEER EL ARCHIVO "matriculas.txt" Y GUARDARLOS EN UN ARRAYLIST
        for (String linea : lineas) {
            try {
                lista.add(Matricula.desdeLinea(linea));
            } catch (Exception e) {
                System.out.println("Línea inválida en matriculas.txt: " + linea);
            }
        }
        return lista;
    }

    public static void guardarMatriculas(ArrayList<Matricula> lista) {  //GUARDAR
        ArrayList<String> lineas = new ArrayList<>();
        for (Matricula m : lista) {
            lineas.add(m.aLinea());
        }
        Archivos.escribirLineas("matriculas.txt", lineas);  //FUNCION PARA GUARDAR LAS MATRICULAS CONVERTIDAS CON aLinea() EN UN .txt
    }

    //  ASISTENCIAS
    public static ArrayList<Asistencia> cargarAsistencias() {   //CARGAR
        ArrayList<Asistencia> lista = new ArrayList<>();
        ArrayList<String> lineas = Archivos.leerLineas("asistencias.txt");  //FUNCION PARA LEER EL ARCHIVO "asistencias.txt" Y GUARDARLOS EN UN ARRAYLIST
        for (String linea : lineas) {
            try {
                lista.add(Asistencia.desdeLinea(linea));
            } catch (Exception e) {
                System.out.println("Línea inválida en asistencias.txt: " + linea);
            }
        }
        return lista;
    }

    public static void guardarAsistencias(ArrayList<Asistencia> lista) {    //GUARDAR
        ArrayList<String> lineas = new ArrayList<>();
        for (Asistencia a : lista) {
            lineas.add(a.aLinea());
        }
        Archivos.escribirLineas("asistencias.txt", lineas); //FUNCION PARA GUARDAR LAS ASISTENCIAS CONVERTIDAS CON aLinea() EN UN .txt
    }
}
