public class Main {
    public static void main(String[] args) {

        // Crear carrera
        Carrera carrera = new Carrera("Programación");

        // Crear estudiantes
        Estudiante e1 = new Estudiante();
        e1.setNombre("Juan");
        e1.setApellido("Pérez");
        e1.setEdad(20);
        e1.setCarrera("Programación");

        Estudiante e2 = new Estudiante();
        e2.setNombre("María");
        e2.setApellido("Gómez");
        e2.setEdad(22);
        e2.setCarrera("Programación");

        // Crear materias
        Materia m1 = new Materia("Matemática I", "MAT101", 6, 8.5);
        Materia m2 = new Materia("Inglés Técnico", "ING102", 4, 9.0);
        Materia m3 = new Materia("Programación I", "PRO103", 8, 7.5);

        // Asignar materias a los estudiantes
        e1.agregarMateria(m1);
        e1.agregarMateria(m3);

        e2.agregarMateria(m2);
        e2.agregarMateria(m3);

        // Agregar estudiantes a la carrera
        carrera.agregarEstudiante(e1);
        carrera.agregarEstudiante(e2);

        // Mostrar promedios
        System.out.println("Promedio de " + e1.getNombre() + ": " + e1.getPromedio());
        System.out.println("Promedio de " + e2.getNombre() + ": " + e2.getPromedio());

        // Listar estudiantes de la carrera
        carrera.listarEstudiantes();

        // Buscar estudiante
        Estudiante encontrado = carrera.buscarEstudiante("María");
        if (encontrado != null) {
            System.out.println("Se encontró a la estudiante: " + encontrado.getNombre());
        } else {
            System.out.println("Estudiante no encontrado.");
        }

        // Crear universidad y agregar estudiantes
        Universidad uni = new Universidad("UNViMe", "San Luis");
        uni.agregarEstudiante(e1);
        uni.agregarEstudiante(e2);

        System.out.println(uni);
    }
}
