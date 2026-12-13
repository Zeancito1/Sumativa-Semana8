package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;

/**
 * Crea instancias de prueba de cada tipo de servicio turístico.
 */
public class GestorServicios {

    public void crearServiciosDePrueba() {
        RutaGastronomica ruta1 = new RutaGastronomica("Sabores del Sur", 4, 3);
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta del Kuchen", 3, 5);

        PaseoLacustre paseo1 = new PaseoLacustre("Atardecer en el Lago Llanquihue", 2, "Catamarán");
        PaseoLacustre paseo2 = new PaseoLacustre("Navegación a Isla Loreley", 3, "Bote a motor");

        ExcursionCultural excursion1 = new ExcursionCultural("Herencia Alemana", 5, "Museo Histórico de Frutillar");
        ExcursionCultural excursion2 = new ExcursionCultural("Huellas del Sur", 4, "Fuerte Bulnes de Puerto Montt");

        System.out.println("=== Rutas Gastronómicas ===");
        System.out.println(ruta1);
        System.out.println(ruta2);

        System.out.println("\n=== Paseos Lacustres ===");
        System.out.println(paseo1);
        System.out.println(paseo2);

        System.out.println("\n=== Excursiones Culturales ===");
        System.out.println(excursion1);
        System.out.println(excursion2);
    }
}
