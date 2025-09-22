package models;

import java.util.HashSet;

public class Pais {
    private String nombre;
    private HashSet<Provincia> provincias; // que es ?

    public Pais(String nombre) {
        this.nombre = nombre;
        this.provincias = new HashSet<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public HashSet<Provincia> getProvincias() {
        return provincias;
    }

    public void agregarProvincia(Provincia provincia) {
        provincias.add(provincia);
    }

    public void eliminarProvincia(Provincia provincia) {
        provincias.remove(provincia);
    }

    @Override
    public String toString() {
        return "País: " + nombre;
    }
}
