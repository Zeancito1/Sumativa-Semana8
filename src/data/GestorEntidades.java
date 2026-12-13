package data;

import exception.DatoInvalidoException;
import model.ColaboradorExterno;
import model.Direccion;
import model.ExcursionCultural;
import model.GuiaTuristico;
import model.PaseoLacustre;
import model.Persona;
import model.Registrable;
import model.RutaGastronomica;
import model.ServicioTuristico;
import model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Semana 8: administra en UNA sola colección polimórfica todas las entidades
 * que implementan Registrable (guías, vehículos, colaboradores, servicios, etc.).
 *
 * Usa instanceof para distinguir el tipo real de cada objeto en tiempo de ejecución
 * y aplicar lógica diferenciada.
 */
public class GestorEntidades {

    /** Colección genérica: acepta cualquier clase que cumpla el contrato Registrable. */
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    /**
     * Agrega una entidad a la colección. Rechaza nulos y duplicados
     * (mismo RUT para personas, misma patente para vehículos).
     */
    public void agregar(Registrable entidad) throws DatoInvalidoException {
        if (entidad == null) {
            throw new DatoInvalidoException("No se puede agregar una entidad nula.");
        }
        for (Registrable existente : entidades) {
            if (existente instanceof Persona && entidad instanceof Persona) {
                if (((Persona) existente).getRut().equals(((Persona) entidad).getRut())) {
                    throw new DatoInvalidoException("RUT duplicado: " + ((Persona) entidad).getRut()
                            + " ya está registrado.");
                }
            } else if (existente instanceof Vehiculo && entidad instanceof Vehiculo) {
                if (((Vehiculo) existente).getPatente().equals(((Vehiculo) entidad).getPatente())) {
                    throw new DatoInvalidoException("Patente duplicada: " + ((Vehiculo) entidad).getPatente()
                            + " ya está registrada.");
                }
            }
        }
        entidades.add(entidad);
    }

    public int total() {
        return entidades.size();
    }

    /** Copia de la colección (no se expone la lista interna). */
    public List<Registrable> listar() {
        return new ArrayList<>(entidades);
    }

    /** Polimorfismo: cada objeto responde con su propia versión de mostrarResumen(). */
    public List<String> listarResumenes() {
        List<String> lineas = new ArrayList<>();
        for (Registrable entidad : entidades) {
            lineas.add(entidad.mostrarResumen());
        }
        return lineas;
    }

    /**
     * Recorre la colección con for-each y usa instanceof para aplicar
     * una lógica distinta según la clase real de cada objeto.
     * El orden importa: se pregunta primero por las clases más específicas.
     */
    public List<String> analizarPorTipo() {
        List<String> lineas = new ArrayList<>();
        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                String nivel = guia.getAniosExperiencia() >= 5 ? "guía senior" : "guía en formación";
                lineas.add("GuiaTuristico -> " + guia.getNombreCompleto() + ": " + nivel
                        + " (idioma: " + guia.getIdioma() + ")");
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                String uso = vehiculo.getCapacidadPasajeros() >= 15 ? "apto para grupos grandes" : "apto para grupos pequeños";
                lineas.add("Vehiculo -> " + vehiculo.getPatente() + ": " + uso
                        + " (" + vehiculo.getCapacidadPasajeros() + " pasajeros)");
            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                lineas.add("ColaboradorExterno -> " + colaborador.getNombreCompleto() + ": requiere coordinar con "
                        + colaborador.getEmpresa() + " (" + colaborador.getEspecialidad() + ")");
            } else if (entidad instanceof ServicioTuristico) {
                ServicioTuristico servicio = (ServicioTuristico) entidad;
                String categoria = servicio instanceof PaseoLacustre ? "paseo lacustre"
                        : servicio instanceof RutaGastronomica ? "ruta gastronómica"
                        : servicio instanceof ExcursionCultural ? "excursión cultural"
                        : "servicio genérico";
                lineas.add("ServicioTuristico -> " + servicio.getNombre() + ": " + categoria
                        + " de " + servicio.getDuracionHoras() + " h");
            } else if (entidad instanceof Persona) {
                Persona persona = (Persona) entidad;
                lineas.add("Persona (" + persona.getTipo() + ") -> " + persona.getNombreCompleto()
                        + ": sin lógica específica");
            } else {
                lineas.add("Otra entidad -> " + entidad.mostrarResumen());
            }
        }
        return lineas;
    }

    /** Cuenta cuántos objetos hay de cada clase usando instanceof. */
    public String contarPorTipo() {
        int guias = 0;
        int vehiculos = 0;
        int colaboradores = 0;
        int servicios = 0;
        int otrasPersonas = 0;
        for (Registrable entidad : entidades) {
            if (entidad instanceof GuiaTuristico) {
                guias++;
            } else if (entidad instanceof Vehiculo) {
                vehiculos++;
            } else if (entidad instanceof ColaboradorExterno) {
                colaboradores++;
            } else if (entidad instanceof ServicioTuristico) {
                servicios++;
            } else if (entidad instanceof Persona) {
                otrasPersonas++;
            }
        }
        return "Total: " + entidades.size() + " | Guías: " + guias + " | Vehículos: " + vehiculos
                + " | Colaboradores externos: " + colaboradores + " | Servicios: " + servicios
                + " | Otras personas: " + otrasPersonas;
    }

    /** Carga datos de ejemplo de varios tipos para poder probar el sistema. */
    public void cargarDatosDeEjemplo() {
        try {
            agregar(new GuiaTuristico("15.222.333-1", "Valentina", "Navarro", "+56 9 5555 6666",
                    "valentina.navarro@correo.cl",
                    new Direccion("Pasaje Los Alerces", 78, "Frutillar", "Los Lagos"), "Español / Inglés", 6));
            agregar(new GuiaTuristico("13.456.789-9", "Tomás", "Reyes", "+56 9 7777 8888",
                    "tomas.reyes@correo.cl",
                    new Direccion("Calle Walker Martínez", 120, "Puerto Varas", "Los Lagos"), "Español / Alemán", 2));
            agregar(new Vehiculo("ABCD12", "Mercedes-Benz", "Sprinter", 19));
            agregar(new Vehiculo("WXYZ34", "Toyota", "Hilux", 5));
            agregar(new ColaboradorExterno("14.555.666-K", "Ignacio", "Soto", "+56 9 2222 3333",
                    "ignacio.soto@correo.cl",
                    new Direccion("Av. Philippi", 305, "Puerto Montt", "Los Lagos"),
                    "FotoSur Ltda.", "Fotografía de tours"));
            agregar(new PaseoLacustre("Atardecer en el Lago Llanquihue", 2, "Catamarán"));
            agregar(new RutaGastronomica("Sabores del Sur", 4, 3));
            agregar(new ExcursionCultural("Herencia Alemana", 5, "Museo Histórico de Frutillar"));
        } catch (DatoInvalidoException e) {
            // Los datos de ejemplo son fijos y válidos; si algo falla es un error de programación.
            throw new IllegalStateException("Datos de ejemplo inválidos: " + e.getMessage(), e);
        }
    }
}
