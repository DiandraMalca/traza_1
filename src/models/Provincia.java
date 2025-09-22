package models;

import java.util.HashSet;

public class Provincia {
    private String nombre;
    private Pais pais;
    private HashSet<Localidad> localidades;

    public Provincia(String nombre, Pais pais) {
        this.nombre = nombre;
        this.pais = pais;
        this.localidades = new HashSet<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public HashSet<Localidad> getLocalidades() {
        return localidades;
    }

    public void agregarLocalidad(Localidad loc) {
        localidades.add(loc);
    }

    public void eliminarLocalidad(Localidad loc) {
        localidades.remove(loc);
    }

    @Override
    public String toString() {
        return "Provincia: " + nombre + " (" + (pais != null ? pais.getNombre() : "sin país") + ")";
    }
}
