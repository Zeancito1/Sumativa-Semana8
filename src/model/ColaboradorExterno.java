package model;

import exception.DatoInvalidoException;
import util.Validador;

/**
 * Representa a un colaborador externo de la agencia (fotógrafo, transportista,
 * guía de apoyo, etc.) que pertenece a otra empresa.
 * Hereda de Persona y agrega datos propios del rol.
 */
public class ColaboradorExterno extends Persona {

    private String empresa;
    private String especialidad;

    public ColaboradorExterno(String rut, String nombre, String apellido,
                              String telefono, String correo, Direccion direccion,
                              String empresa, String especialidad) throws DatoInvalidoException {
        super(rut, nombre, apellido, telefono, correo, direccion);
        setEmpresa(empresa);
        setEspecialidad(especialidad);
    }

    @Override
    public String getTipo() {
        return "Colaborador externo";
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) throws DatoInvalidoException {
        this.empresa = Validador.texto(empresa, "empresa");
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) throws DatoInvalidoException {
        this.especialidad = Validador.texto(especialidad, "especialidad");
    }

    /** Resumen del colaborador: empresa de origen y especialidad. */
    @Override
    public String mostrarResumen() {
        return "[Colaborador externo] " + getNombreCompleto() + " | Empresa: " + empresa
                + " | Especialidad: " + especialidad;
    }

    @Override
    public String toString() {
        return "[Colaborador externo] " + super.toString()
                + " | Empresa: " + empresa
                + " | Especialidad: " + especialidad;
    }
}
