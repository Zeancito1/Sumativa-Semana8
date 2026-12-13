package ui;

import data.GestorEntidades;
import exception.DatoInvalidoException;
import model.ColaboradorExterno;
import model.Direccion;
import model.GuiaTuristico;
import model.Registrable;
import model.Vehiculo;
import util.Validador;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Semana 8: interfaz gráfica básica (Swing) para ingresar y visualizar entidades.
 *
 * Permite crear tres tipos de entidades (guía turístico, vehículo y colaborador externo),
 * las guarda en GestorEntidades y muestra los resúmenes en un área de texto.
 */
public class VentanaRegistro extends JFrame {

    private static final String GUIA = "Guía turístico";
    private static final String VEHICULO = "Vehículo";
    private static final String COLABORADOR = "Colaborador externo";

    private static final String[] CAMPOS_PERSONA = {
            "RUT", "Nombre", "Apellido", "Teléfono", "Correo",
            "Calle", "Número", "Comuna", "Región"};

    private final GestorEntidades gestor;
    private final JComboBox<String> comboTipo = new JComboBox<>(new String[]{GUIA, VEHICULO, COLABORADOR});
    private final JPanel panelFormularios = new JPanel(new CardLayout());
    private final JTextArea areaSalida = new JTextArea();

    /** Campos de texto de cada formulario, indexados por nombre del campo. */
    private final Map<String, JTextField> camposGuia = new LinkedHashMap<>();
    private final Map<String, JTextField> camposVehiculo = new LinkedHashMap<>();
    private final Map<String, JTextField> camposColaborador = new LinkedHashMap<>();

    public VentanaRegistro(GestorEntidades gestor) {
        super("Llanquihue Tour - Registro de entidades");
        this.gestor = gestor;
        construirInterfaz();
    }

    // ------------------------------------------------------------------ construcción

    private void construirInterfaz() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Selector de tipo (arriba)
        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Tipo de entidad a registrar:"));
        arriba.add(comboTipo);
        add(arriba, BorderLayout.NORTH);

        // Formularios (uno por tipo, se alternan con CardLayout)
        panelFormularios.add(crearFormulario(camposGuia, CAMPOS_PERSONA, "Idioma", "Años de experiencia"), GUIA);
        panelFormularios.add(crearFormulario(camposVehiculo, new String[]{}, "Patente", "Marca", "Modelo",
                "Capacidad de pasajeros"), VEHICULO);
        panelFormularios.add(crearFormulario(camposColaborador, CAMPOS_PERSONA, "Empresa", "Especialidad"), COLABORADOR);
        comboTipo.addActionListener(e ->
                ((CardLayout) panelFormularios.getLayout()).show(panelFormularios, (String) comboTipo.getSelectedItem()));

        // Botones
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botones.add(crearBoton("Agregar", e -> agregarEntidad()));
        botones.add(crearBoton("Limpiar formulario", e -> limpiarFormulario()));
        botones.add(crearBoton("Mostrar resúmenes", e -> mostrarResumenes()));
        botones.add(crearBoton("Analizar por tipo (instanceof)", e -> mostrarAnalisis()));
        botones.add(crearBoton("Cargar datos de ejemplo", e -> cargarEjemplos()));

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(panelFormularios, BorderLayout.CENTER);
        centro.add(botones, BorderLayout.SOUTH);
        add(centro, BorderLayout.CENTER);

        // Salida (abajo)
        areaSalida.setEditable(false);
        areaSalida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Salida"));
        scroll.setPreferredSize(new Dimension(900, 220));
        add(scroll, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private JButton crearBoton(String texto, java.awt.event.ActionListener accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(accion);
        return boton;
    }

    /** Crea un formulario con los campos indicados en dos columnas (etiqueta + campo). */
    private JPanel crearFormulario(Map<String, JTextField> destino, String[] comunes, String... propios) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(3, 6, 3, 6);
        c.anchor = GridBagConstraints.WEST;

        int indice = 0;
        for (String nombre : comunes) {
            agregarCampo(panel, destino, nombre, indice++, c);
        }
        for (String nombre : propios) {
            agregarCampo(panel, destino, nombre, indice++, c);
        }
        return panel;
    }

    /** Coloca los campos en dos bloques de columnas para que el formulario no quede muy alto. */
    private void agregarCampo(JPanel panel, Map<String, JTextField> destino, String nombre,
                              int indice, GridBagConstraints c) {
        int fila = indice % 6;
        int bloque = indice / 6;
        JTextField campo = new JTextField(16);
        destino.put(nombre, campo);

        c.gridy = fila;
        c.gridx = bloque * 2;
        c.fill = GridBagConstraints.NONE;
        panel.add(new JLabel(nombre + ":"), c);
        c.gridx = bloque * 2 + 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(campo, c);
    }

    // ------------------------------------------------------------------ acciones

    private void agregarEntidad() {
        try {
            Registrable nueva = crearEntidad();
            gestor.agregar(nueva);
            String resumen = nueva.mostrarResumen();
            areaSalida.append("Registrado -> " + resumen + "\n");
            System.out.println("[GUI] Registrado -> " + resumen); // también por consola
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Entidad registrada correctamente.\n\n" + resumen,
                    "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
        } catch (DatoInvalidoException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Construye el objeto correspondiente al tipo seleccionado en el combo. */
    private Registrable crearEntidad() throws DatoInvalidoException {
        String tipo = (String) comboTipo.getSelectedItem();
        if (GUIA.equals(tipo)) {
            Map<String, JTextField> f = camposGuia;
            return new GuiaTuristico(texto(f, "RUT"), texto(f, "Nombre"), texto(f, "Apellido"),
                    texto(f, "Teléfono"), texto(f, "Correo"), crearDireccion(f),
                    texto(f, "Idioma"),
                    Validador.enteroNoNegativo(texto(f, "Años de experiencia"), "años de experiencia"));
        }
        if (VEHICULO.equals(tipo)) {
            Map<String, JTextField> f = camposVehiculo;
            return new Vehiculo(texto(f, "Patente"), texto(f, "Marca"), texto(f, "Modelo"),
                    Validador.enteroNoNegativo(texto(f, "Capacidad de pasajeros"), "capacidad de pasajeros"));
        }
        Map<String, JTextField> f = camposColaborador;
        return new ColaboradorExterno(texto(f, "RUT"), texto(f, "Nombre"), texto(f, "Apellido"),
                texto(f, "Teléfono"), texto(f, "Correo"), crearDireccion(f),
                texto(f, "Empresa"), texto(f, "Especialidad"));
    }

    private Direccion crearDireccion(Map<String, JTextField> f) throws DatoInvalidoException {
        return new Direccion(texto(f, "Calle"),
                Validador.enteroNoNegativo(texto(f, "Número"), "número de dirección"),
                texto(f, "Comuna"), texto(f, "Región"));
    }

    private String texto(Map<String, JTextField> campos, String nombre) {
        return campos.get(nombre).getText().trim();
    }

    private void limpiarFormulario() {
        for (Map<String, JTextField> campos : List.of(camposGuia, camposVehiculo, camposColaborador)) {
            for (JTextField campo : campos.values()) {
                campo.setText("");
            }
        }
    }

    private void mostrarResumenes() {
        areaSalida.setText("=== Resúmenes (mostrarResumen) - " + gestor.total() + " entidades ===\n");
        for (String linea : gestor.listarResumenes()) {
            areaSalida.append(linea + "\n");
        }
        areaSalida.append(gestor.contarPorTipo() + "\n");
    }

    private void mostrarAnalisis() {
        areaSalida.setText("=== Análisis por tipo con instanceof ===\n");
        for (String linea : gestor.analizarPorTipo()) {
            areaSalida.append(linea + "\n");
        }
    }

    private void cargarEjemplos() {
        // Si ya se cargaron, el gestor rechaza los duplicados y no se vuelve a agregar nada.
        int antes = gestor.total();
        GestorEntidades ejemplos = new GestorEntidades();
        ejemplos.cargarDatosDeEjemplo();
        int nuevos = 0;
        for (Registrable entidad : ejemplos.listar()) {
            try {
                gestor.agregar(entidad);
                nuevos++;
            } catch (DatoInvalidoException e) {
                // ya existía: se omite
            }
        }
        areaSalida.append("Datos de ejemplo cargados: " + nuevos + " nuevos (antes había " + antes + ").\n");
    }
}
