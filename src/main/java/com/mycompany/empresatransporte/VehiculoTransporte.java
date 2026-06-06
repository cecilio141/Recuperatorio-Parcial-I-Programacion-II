/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresatransporte;

/**
 *
 * @author User1
 */
public abstract class VehiculoTransporte {
    private String patente;
    private int capacidad;
    private String empresa;

    public VehiculoTransporte(String patente, int capacidad, String empresa) {
        this.patente = patente;
        this.capacidad = capacidad;
        this.empresa = empresa;
    }
    
    public abstract double calcularCostoBase();

    @Override
    public String toString() {
        return "patente: " + patente + ", capacidad: " + capacidad + ", empresa: " + empresa;
    }
    

    
}
