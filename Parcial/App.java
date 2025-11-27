package Parcial;
import java.util.Scanner;

/**
 * Herencia y polimorfismos
 * Polimorfismo -> Sobrecarga de métodos (misma clase) y Sobreescritura de métodos (herencia)
 **/

class Persona {
    private String nombre, apellido;
    private int dni;

    public Persona(String nombre, String apellido, int dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    @Override // polimorfismo -> sobreescritura
    public String toString() {
        return "- " + this.apellido + ", " + this.nombre + " (DNI: " + this.dni + ")";
    }
    
    // Getters necesarios para el otro archivo
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getDni() { return dni; }
}

class Estudiantes extends Persona {
    private String carrera;

    public Estudiantes(String nombre, String apellido, int dni, String carrera) {
        super(nombre, apellido, dni);
        this.carrera = carrera;
    }

    public Estudiantes(String nombre, String apellido, int dni) {
        super(nombre, apellido, dni);
        this.carrera = "Sin definir";
    }

    public void modificarCarrera(String nuevaCarrera) {
        this.carrera = nuevaCarrera;
    }

    @Override // polimorfismo -> sobreescritura
    public String toString() {
        return super.toString() + " - Carrera: " + this.carrera;
    }
    
    // Método implementado según el apunte de tu amigo
    public void mostrarAdicional() {
        // Implementación vacía o mensaje si fuera necesario
    }
}

class Materia {
    private String nombre;

    public Materia(String nombre) {
        this.nombre = nombre;
    }

    public String toString() {
        return "- " + this.nombre;
    }
}

interface InformeDeDatos {
    public String informe();
    // Según el ejercicio de tu amigo, deberíamos agregar esto, 
    // pero para que compile App.java sin modificar todo, lo dejamos opcional o comentado
    // public void mostrarAdicional(); 
}

class Docentes extends Persona implements InformeDeDatos {
    private Materia[] materias;

    public Docentes(String nombre, String apellido, int dni, Materia[] materias) {
        super(nombre, apellido, dni);
        this.materias = materias;
    }

    @Override
    public String informe() {
        return "El docente " + super.toString() + " dicta materias:";
    }

    public void mostrarMaterias() {
        if (materias != null) {
            for (Materia materia : materias) {
                System.out.println(materia.toString());
            }
        }
    }
    
    // Simulación del método adicional mencionado en Java2.java
    public void mostrarAdicional() {
        mostrarMaterias();
    }

    @Override // polimorfismo -> sobreescritura
    public String toString() {
        return super.toString();
    }
}

class Padre {
    public static void mostrar() {
        System.out.println("Padre");
    }
}

class Hijo extends Padre {
    public static void mostrar() {
        System.out.println("Hijo");
    }
}

public class App {
    public static void main(String[] args) {
        /* Pruebas comentadas
        Estudiantes estudiante = new Estudiantes("María", "Gómez", 87654321, "ISI");
        estudiante.modificarCarrera("TUP");
        Materia isi = new Materia("ISI");
        Materia tup = new Materia("TUP");
        Materia[] materias = { isi, tup };
        Docentes docente = new Docentes("Facundo", "Uferer", 12345678, materias);

        System.out.println(estudiante.toString());
        System.out.println(docente.toString());
        docente.mostrarMaterias();
        */

        Padre p = new Hijo();
        p.mostrar(); // Imprime "Padre" porque el método es static (ocultamiento, no override)
    }
}