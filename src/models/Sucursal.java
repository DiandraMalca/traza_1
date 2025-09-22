package models;

import java.util.Objects;

public class Sucursal {
    private int id;
    private String nombre;
    private Domicilio domicilio;

    public Sucursal(int id, String nombre, Domicilio domicilio) {
        this.id = id;
        this.nombre = nombre;
        this.domicilio = domicilio;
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

    public Domicilio getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Domicilio domicilio) {
        this.domicilio = domicilio;
    }

    @Override
    public String toString() {
        return "Sucursal{" + "id=" + id + ", nombre='" + nombre + '\'' +
                ", domicilio=" + (domicilio != null ? domicilio.toString() : "sin domicilio") + "}";
    }

    // equals/hashCode para que HashSet funcione bien (identificamos por id)
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Sucursal))
            return false;
        Sucursal s = (Sucursal) o;
        return id == s.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
