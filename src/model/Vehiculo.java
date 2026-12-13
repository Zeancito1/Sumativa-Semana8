package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa un vehículo de la agencia (van, bus, camioneta) usado en los tours.
 * No es una persona, pero también es una entidad gestionable: implementa Registrable.
 */
public class Vehiculo implements Registrable {

    private String patente;
    private String marca;
    private String modelo;
    private int capacidadPasajeros;

    public Vehiculo(String patente, String marca, String modelo, int capacidadPasajeros)
            throws DatoInvalidoException {
        setPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setCapacidadPasajeros(capacidadPasajeros);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) throws DatoInvalidoException {
        this.patente = Validador.patente(patente);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) throws DatoInvalidoException {
        this.marca = Validador.texto(marca, "marca");
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) throws DatoInvalidoException {
        this.modelo = Validador.texto(modelo, "modelo");
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) throws DatoInvalidoException {
        this.capacidadPasajeros = Validador.enteroPositivo(capacidadPasajeros, "capacidad de pasajeros");
    }

    /** Resumen del vehículo: patente, marca/modelo y capacidad. */
    @Override
    public String mostrarResumen() {
        return "[Vehículo] " + patente + " | " + marca + " " + modelo
                + " | Capacidad: " + capacidadPasajeros + " pasajeros";
    }

    @Override
    public String toString() {
        return mostrarResumen();
    }
}
