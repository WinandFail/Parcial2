package com.example.parcial2;

public class Inmueble {
    private String tipo;
    private String ciudad;
    private int numHabitaciones;
    private int numPisos;
    private double precio;
    public Inmueble(String tipo, String ciudad, int numHabitaciones, int numPisos, double precio) {
        this.tipo = tipo;
        this.ciudad = ciudad;
        this.numHabitaciones = numHabitaciones;
        this.numPisos = numPisos;
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getNumHabitaciones() {
        return numHabitaciones;
    }

    public void setNumHabitaciones(int numHabitaciones) {
        this.numHabitaciones = numHabitaciones;
    }

    public int getNumPisos() {
        return numPisos;
    }

    public void setNumPisos(int numPisos) {
        this.numPisos = numPisos;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Inmueble{" +
                "tipo='" + tipo + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", numHabitaciones=" + numHabitaciones +
                ", numPisos=" + numPisos +
                ", precio=" + precio +
                '}';
    }
}
