import java.util.Scanner;

public class PruebaLibroCalificaciones {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        LibroCalificaciones miLibroCalificaciones = new LibroCalificaciones("Programación Orientada a Objetos","Ana Luisa ",4);

        System.out.println("El nombre inicial del curso: es "+ miLibroCalificaciones.getNombreCurso());

        System.out.println("El profesor es: "+ miLibroCalificaciones.getNombreProfesor());

        System.out.println("y las horas a la semana son: "+ miLibroCalificaciones.getHoras());

        System.out.print("\nIngrese el nombre del curso: ");
        String nombreCurso = entrada.nextLine();

        System.out.print("Ingrese el nombre del profesor: ");
        String nombreProfesor = entrada.nextLine();

        System.out.print("Ingrese las horas del curso a la semana: ");
        int horas = entrada.nextInt();

  
        miLibroCalificaciones.setNombreCurso(nombreCurso);
        miLibroCalificaciones.setNombreProfesor(nombreProfesor);
        miLibroCalificaciones.setHoras(horas);

        miLibroCalificaciones.mostrarMensaje();

        entrada.close();
    }
}