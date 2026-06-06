/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresatransporte;

/**
 *
 * @author User1
 */
public class Colectivo extends VehiculoTransporte{

    public Colectivo(String patente, int capacidad, String empresa) {
        super(patente, capacidad, empresa);
    }

    @Override
    public double calcularCostoBase() {
        return 1000;
    }
    
    public String toString() {
        return "TipoVehiculo: Colectivo" + super.toString();
    }
    
}
