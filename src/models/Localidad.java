package models;

import java.util.HashSet;

public class Localidad {
    private String nombre;
    private Provincia provincia;
    private HashSet<Domicilio> domicilios;

    public Localidad(String nombre, Provincia provincia) {
        this.nombre = nombre;
        this.provincia = provincia;
        this.domicilios = new HashSet<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public HashSet<Domicilio> getDomicilios() {
        return domicilios;
    }

    public void agregarDomicilio(Domicilio d) {
        domicilios.add(d);
    }

    public void eliminarDomicilio(Domicilio d) {
        domicilios.remove(d);
    }

    @Override
    public String toString() {
        return "Localidad: " + nombre + " (" + (provincia != null ? provincia.getNombre() : "sin provincia") + ")";
    }
}
