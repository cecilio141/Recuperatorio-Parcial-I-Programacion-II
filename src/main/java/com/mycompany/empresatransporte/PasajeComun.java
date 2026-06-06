/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresatransporte;

/**
 *
 * @author User1
 */
public class PasajeComun implements Pasaje{

    private VehiculoTransporte vehiculo;

    public PasajeComun(VehiculoTransporte vehiculo) {
        this.vehiculo = vehiculo;
    }
    
    
    

    @Override
    public double calcularCostoFinal() {
        return vehiculo.calcularCostoBase();
    }

    @Override
    public String toString() {
        return "PasajeComun";
        
    }
    
    
    
    
}
