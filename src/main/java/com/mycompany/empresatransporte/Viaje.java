/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresatransporte;

/**
 *
 * @author User1
 */
public class Viaje {
    private String nombrePasajero;
    private VehiculoTransporte vehiculo;
    private Pasaje pasaje;

    public Viaje(String nombrePasajero, VehiculoTransporte vehiculo, Pasaje pasaje) {
        this.nombrePasajero = nombrePasajero;
        this.vehiculo = vehiculo;
        this.pasaje = pasaje;
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public VehiculoTransporte getVehiculo() {
        return vehiculo;
    }

    public Pasaje getPasaje() {
        return pasaje;
    }

    @Override
    public String toString() {
        return "Viaje: " + "Pasajero: " + nombrePasajero +", "+ vehiculo +", "+ ", pasaje=" + pasaje;
    }
    
    
    
    
    
}
