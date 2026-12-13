package ui;

import data.GestorEntidades;

import javax.swing.SwingUtilities;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Clase principal de la Semana 8: interfaces, polimorfismo e instanceof.
 *
 * 1) Carga entidades de ejemplo (guías, vehículos, colaborador, servicios) en GestorEntidades.
 * 2) Muestra por consola los resúmenes y el análisis con instanceof.
 * 3) Abre la ventana gráfica para ingresar nuevas entidades y visualizarlas.
 */
public class MainSemana8 {

    public static void main(String[] args) {
        // Salida en UTF-8 para que se vean bien tildes y ñ en la consola.
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        System.out.println("==============================================");
        System.out.println("   LLANQUIHUE TOUR - Entidades registrables");
        System.out.println("==============================================");

        GestorEntidades gestor = new GestorEntidades();
        gestor.cargarDatosDeEjemplo();

        System.out.println("\n=== Resúmenes (polimorfismo con mostrarResumen) ===");
        gestor.listarResumenes().forEach(System.out::println);

        System.out.println("\n=== Análisis por tipo (instanceof) ===");
        gestor.analizarPorTipo().forEach(System.out::println);

        System.out.println("\n" + gestor.contarPorTipo());
        System.out.println("\nAbriendo la interfaz gráfica...");

        SwingUtilities.invokeLater(() -> new VentanaRegistro(gestor).setVisible(true));
    }
}
