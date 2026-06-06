/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.empresatransporte;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

/**
 *
 * @author User1
 */
public class EmpresaDeTransporte {
    private static Scanner scanner = new Scanner(System.in);
        
    private String nombre;
    private ArrayList<Viaje> viajes;

    public EmpresaDeTransporte(String nombre){
        this.nombre = nombre;
        this.viajes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }
    
    
    

    public void agregarViaje(){
        System.out.println("Ingresa el nombre del pasajero");
        String nombrePasajero = scanner.next();
        System.out.println("Ingresa en que tipo de vehiculo te vas a transportar");
        System.out.println("1)_Colectivo");
        System.out.println("2)_Tren");
        System.out.println("3)_Subte");
        int tipoViaje = ingresarEntero();
        while(tipoViaje != 1 && tipoViaje != 2 && tipoViaje != 3){
            System.out.println("Ingrese un numero valido");
            tipoViaje = ingresarEntero();
        }
        System.out.println("Ingrese la patente del vehiculo");
        String patente = scanner.next();
        System.out.println("Ingrese la capacidad de los pasajeros del vehiculo");
        int capacidad = ingresarEntero();
        System.out.println("Que tipo de pasaje utilizas?");
        System.out.println("1)_Comun");
        System.out.println("2)_Estudiante");
        System.out.println("3)_Jubilado");
        int tipoPasaje = ingresarEntero();
        while(tipoPasaje != 1 && tipoViaje != 2 && tipoViaje != 3){
            System.out.println("Ingrese un numero valido");
            tipoPasaje = ingresarEntero();
        }
        VehiculoTransporte vehiculo = null;
        switch(tipoViaje){
            case 1:
                vehiculo = new Colectivo(patente, capacidad, this.getNombre());
                break;
            case 2:
                vehiculo = new Tren(patente, capacidad, this.getNombre());
                break;
            case 3:
                vehiculo = new Subte(patente, capacidad, this.getNombre());
                break;
    }
        Pasaje pasaje = null;
        switch(tipoPasaje){
            case 1:
                pasaje = new PasajeComun(vehiculo);
                break;
            case 2:
                pasaje = new PasajeEstudiante(vehiculo);
                break;
            case 3:
                pasaje = new PasajeJubilado(vehiculo);
                break;
        }
        Viaje viaje = null;
        viaje = new Viaje(nombrePasajero, vehiculo, pasaje);
        
        viajes.add(viaje);
        System.out.println(viaje.toString());
    }
    
    public void mostrarViajesRealizados(){
        for(Viaje v : viajes){
            System.out.println(v.toString());        
        }
    }
    
    public static int ingresarEntero(){
    while(true){
        int entero;
        try{
            entero = scanner.nextInt();
            return entero;
        }catch(InputMismatchException e){
            System.out.println("Error, debe ingresar un numero entero, pruebe nuevamente");
            scanner.next();
        }   
    }
}
    public void ordenarViajesPorCosto(){
        int total = viajes.size();
        for(int i = 0; i < total - 1; i++){
            for(int j = 0; j < total - 1; j++){
                if(viajes.get(j+1).getPasaje().calcularCostoFinal() < viajes.get(j).getPasaje().calcularCostoFinal()){
                    Viaje aux = viajes.get(j);
                    viajes.set(j, viajes.get(j+1));
                    viajes.set(j+1, aux);
                }
            }
        
        }
         for(Viaje v : viajes){
            System.out.println("Costo del viaje: "+v.getPasaje().calcularCostoFinal());
            System.out.println(v.toString());
        }
    }
    
    public void ordenarViajesPorNombre(){
    int total = viajes.size();
        for(int i = 0; i < total - 1; i++){
            for(int j = 0; j < total - 1; j++){
                if(viajes.get(j+1).getNombrePasajero().compareTo(viajes.get(j).getNombrePasajero()) < 0){
                    Viaje aux = viajes.get(j);
                    viajes.set(j, viajes.get(j+1));
                    viajes.set(j+1, aux);
                }
            }
        
        }
        for(Viaje v : viajes){
            System.out.println(v.toString());
        }
    }
    
    public void mostrarTotalRecaudado(){
        double total = 0;
        if(viajes.isEmpty()){
            System.out.println("No hay viajes por el momento");
        }else{
        for(Viaje v : viajes){
            total += v.getVehiculo().calcularCostoBase();}
        }System.out.println("Total recaudado: "+ total);
    }
    
}
