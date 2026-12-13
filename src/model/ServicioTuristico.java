package model;

/**
 * Superclase que representa un servicio turístico genérico de Llanquihue Tour.
 */
public class ServicioTuristico implements Registrable {
    protected String nombre;
    protected int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getDuracionHoras() { return duracionHoras; }
    public void setDuracionHoras(int duracionHoras) { this.duracionHoras = duracionHoras; }

    /** Resumen genérico del servicio. Las subclases lo sobrescriben con su dato propio. */
    @Override
    public String mostrarResumen() {
        return "[Servicio] " + nombre + " | " + duracionHoras + " h";
    }

    @Override
    public String toString() {
        return "Servicio: " + nombre + " | Duración: " + duracionHoras + " horas";
    }
}
