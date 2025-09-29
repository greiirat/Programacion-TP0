import java.util.ArrayList;
import java.util.List;

public class Estudiante {

    private static int contador = 1;

    private int id;
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private int promedio; // ahora es entero
    private List<Materia> materias;

    public Estudiante() {
        setId();
        materias = new ArrayList<>();
    }

    public int getId() {
        return id;
    }
    private void setId() {
        this.id = contador++;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        if (apellido != null && !apellido.trim().isEmpty()) {
            this.apellido = apellido;
        } else {
            throw new IllegalArgumentException("El apellido no puede estar vacío.");
        }
    }

    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        if (edad >= 17) {
            this.edad = edad;
        } else {
            throw new IllegalArgumentException("La edad debe ser mayor o igual a 17 años.");
        }
    }

    public String getCarrera() {
        return carrera;
    }
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getPromedio() {
        return promedio;
    }

    // --- Métodos de relación con Materia ---
    public void agregarMateria(Materia materia) {
        materias.add(materia);
        calcularPromedio();
    }

    public void calcularPromedio() {
        if (materias.isEmpty()) {
            this.promedio = 0;
        } else {
            double suma = 0;
            for (Materia m : materias) {
                suma += m.getCalificacion(); // sigue siendo double
            }
            // redondeamos o truncamos a int
            this.promedio = (int) Math.round(suma / materias.size());
        }
    }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nNombre: " + nombre + " " + apellido +
               "\nEdad: " + edad +
               "\nCarrera: " + carrera +
               "\nPromedio: " + promedio + "\n";
    }
}
