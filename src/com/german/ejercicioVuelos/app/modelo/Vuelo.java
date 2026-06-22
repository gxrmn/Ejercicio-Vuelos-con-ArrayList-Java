package com.german.ejercicioVuelos.app.modelo;

import java.util.Date;

public class Vuelo implements Comparable<Vuelo>{

    private String nombre;
    private String origen;
    private String destino;
    private Date fecha;
    private Integer cantidadPasajeros;

    public Vuelo(String nombre, String origen, String destino, Date fecha, Integer  cantidadPasajeros) {
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.fecha = fecha;
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public String getNombre() {
        return nombre;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public Date getFecha() {
        return fecha;
    }

    public Integer getCantidadPasajeros(){
        return cantidadPasajeros;
    }

    @Override
    public String toString() {
        return "nombre='" + nombre + '\'' +
                ", origen='" + origen + '\'' +
                ", destino='" + destino + '\'' +
                ", fecha=" + fecha +
                ", cantidadPasajeros=" + cantidadPasajeros;
    }

    @Override
    public int compareTo(Vuelo o) {
        if(o == null){
            return 0;
        }
        else{
            return this.fecha.compareTo(o.fecha);
        }
    }
}
