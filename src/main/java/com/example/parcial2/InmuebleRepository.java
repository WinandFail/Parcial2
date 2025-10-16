package com.example.parcial2;

import java.util.ArrayList;
import java.util.List;

public class InmuebleRepository {
    private static InmuebleRepository instancia;
    private List<Inmueble> inmuebles;

    private InmuebleRepository() {
        inmuebles = new ArrayList<>();
    }

    public static InmuebleRepository getInstancia() {
        if (instancia == null) {
            instancia = new InmuebleRepository();
        }
        return instancia;
    }

    public List<Inmueble> getInmuebles() {
        return new ArrayList<>(inmuebles);
    }

    public void agregarInmueble (Inmueble inmueble) {
        inmuebles.add(inmueble);
    }

    public void eliminarInmueble (Inmueble inmueble) {
        inmuebles.removeIf(i -> i.getTipo().equals(inmueble.getTipo()));
    }

}
