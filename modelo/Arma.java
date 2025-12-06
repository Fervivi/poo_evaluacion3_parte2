package cl.fernando.evaluacion3.modelo;

public class Arma {

    private int id;
    private String nombre;
    private double precision;

    public Arma() {
    }

    public Arma(int id, String nombre, double precision) {
        this.id = id;
        this.nombre = nombre;
        this.precision = precision;
    }

    public Arma(String nombre, double precision) {
        this.nombre = nombre;
        this.precision = precision;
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

    public double getPrecision() {
        return precision;
    }

    public void setPrecision(double precision) {
        this.precision = precision;
    }
}