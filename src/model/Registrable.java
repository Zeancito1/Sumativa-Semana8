package model;

/**
 * Contrato de comportamiento común para toda entidad que pueda ser
 * gestionada por Llanquihue Tour (personas, vehículos, servicios, etc.).
 *
 * Cada clase que la implemente decide cómo presentar su propio resumen.
 */
public interface Registrable {

    /**
     * Devuelve un resumen de una línea con los datos más relevantes de la entidad.
     * Se retorna como texto para poder mostrarlo tanto en consola como en la GUI.
     */
    String mostrarResumen();
}
