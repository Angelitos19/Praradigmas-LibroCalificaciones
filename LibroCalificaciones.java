public class LibroCalificaciones {

    private String nombreCurso;
    private String nombreProfesor;
    private int horas;

    public LibroCalificaciones(String nombreCurso,String nombreProfesor,int horas) {

        this.nombreCurso = nombreCurso;
        this.nombreProfesor = nombreProfesor;
        this.horas = horas;
    }

    // Setter para el nombre del curso
    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    // Setter para el nombre del profesor
    public void setNombreProfesor(String nombreProfesor) {
        this.nombreProfesor = nombreProfesor;
    }

    // Setter para las horas
    public void setHoras(int horas) {
        this.horas = horas;
    }

    // Getter del nombre del curso
    public String getNombreCurso() {
        return nombreCurso;
    }

    // Getter del nombre del profesor
    public String getNombreProfesor() {
        return nombreProfesor;
    }

    // Getter de las horas
    public int getHoras() {
        return horas;
    }


    public void mostrarMensaje() {

        System.out.println("\nBienvenido al libro de calificaciones");
        System.out.println("Nombre del curso: " + getNombreCurso());
        System.out.println("Profesor: " + getNombreProfesor());
        System.out.println("Horas a la semana: " + getHoras());
    }
}