/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresatransporte;

/**
 *
 * @author User1
 */
public class Subte extends VehiculoTransporte{

    public Subte(String patente, int capacidad, String empresa) {
        super(patente, capacidad, empresa);
    }

    @Override
    public double calcularCostoBase() {
        return 1500;
    }
    public String toString() {
        return "TipoVehiculo: subte" + super.toString();
    }
           
}
