package models;

public class Domicilio {
    private String calle;
    private int numero;
    private Localidad localidad;

    public Domicilio(String calle, int numero, Localidad localidad) {
        this.calle = calle;
        this.numero = numero;
        this.localidad = localidad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Localidad getLocalidad() {
        return localidad;
    }

    public void setLocalidad(Localidad localidad) {
        this.localidad = localidad;
    }

    @Override
    public String toString() {
        String loc = (localidad != null) ? localidad.getNombre() : "sin localidad";
        return calle + " " + numero + " (" + loc + ")";
    }
}
