package models;

import java.util.HashSet;
import java.util.Objects;

public class Empresa {
    private int id;
    private String nombre;
    private String cuil;
    private HashSet<Sucursal> sucursales;

    public Empresa(int id, String nombre, String cuil) {
        this.id = id;
        this.nombre = nombre;
        this.cuil = cuil;
        this.sucursales = new HashSet<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCuil() {
        return cuil;
    }

    public void setCuil(String cuil) {
        this.cuil = cuil;
    }

    public HashSet<Sucursal> getSucursales() {
        return sucursales;
    }

    public void agregarSucursal(Sucursal s) {
        sucursales.add(s);
    }

    public void eliminarSucursal(Sucursal s) {
        sucursales.remove(s);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empresa{id=").append(id)
                .append(", nombre='").append(nombre).append('\'')
                .append(", cuil='").append(cuil).append('\'')
                .append(", sucursales=[");
        boolean primero = true;
        for (Sucursal s : sucursales) {
            if (!primero)
                sb.append("; ");
            sb.append(s.getNombre()).append(" (id=").append(s.getId()).append(")");
            primero = false;
        }
        sb.append("]}");
        return sb.toString();
    }

    // equals/hashCode por id (útil para HashSet)
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Empresa))
            return false;
        Empresa e = (Empresa) o;
        return id == e.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
