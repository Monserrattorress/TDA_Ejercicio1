import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Alumno {
    int id;
    String nombre;
    double calificacion;

    public Alumno(int id, String nombre, double calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return "Alumno id=" + id + ", nombre='" + nombre + "', calificación=" + calificacion ;
    }
}

public class App3 {
    public static void main(String[] args) {
        List<Alumno> lista = new ArrayList<>();

        lista.add(new Alumno(1, "Venecia Tores", 100));
        lista.add(new Alumno(2, "Carlos Maxiliano Martinez Roman", 98));
        lista.add(new Alumno(3, "Angelica Tapia", 90));
        lista.add(new Alumno(4, "Kristel Torres", 73));
        lista.add(new Alumno(5, "Monserrat Torres", 45));
        lista.add(new Alumno(6, "Samuel Pimentel", 66));

        double suma = 0;
        for (Alumno a : lista) {
            suma += a.calificacion;
        }
        double promedio = suma / lista.size();
        System.out.println("Promedio de calificaciones: " + promedio);

        for (Alumno a : lista) {
            if (a.calificacion < 60){
                lista.remove(a);
            }
        }
        

        System.out.println("Lista después de eliminar reprobados:");
        for (Alumno a : lista) {
            System.out.println(a);
        }
    }
}