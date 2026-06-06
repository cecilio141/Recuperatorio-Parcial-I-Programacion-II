/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.empresatransporte;
import java.util.Scanner;

import java.util.ArrayList;
import java.util.InputMismatchException;

/**
 *
 * @author User1
 */
public class EmpresaTransporte {
    private static Scanner scanner = new Scanner(System.in); //declaro aca asi se puede utiilziar el scanner en otros metodos
    public static void main(String[] args) {
        EmpresaDeTransporte empresa = new EmpresaDeTransporte("Pepes viajes");
            

        int numero = 0;

        
        do{
            System.out.println("=== MENU DE TRANSPORTES ===");
            System.out.println("1)_Agregar viaje");
            System.out.println("2)_Mostrar todos los viajes");
            System.out.println("3)_Ordenar viajes por costo");
            System.out.println("4)_Ordenar viajes por nombre de pasajero");
            System.out.println("5)_Mostrar total recaudado");
            System.out.println("6)_Salir");
            
            numero = ingresarEntero();
                switch(numero){
                 case 1:
                     empresa.agregarViaje();
                    break;        
                 case 2:
                     empresa.mostrarViajesRealizados();
                     break;
                 case 3:
                     empresa.ordenarViajesPorCosto();
                     break;                    
                 case 4:
                     empresa.ordenarViajesPorNombre();

                 case 5:
                     empresa.mostrarTotalRecaudado();

                     
                 }
            
            

        }while(numero != 6);


    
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
    }

 
