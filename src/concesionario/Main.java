/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionario;


import java.util.concurrent.Semaphore;

/**
 * Clase principal del programa
 * Se simula el concesionario con varios clientes y vehiculos limitados
 */
public class Main {
    
    
    public static void  main(String[] args) {
    
    //semaforo con 4 permisos(que estan disponibles)
    
    Semaphore semaforoVehiculos = new Semaphore(4);
    
    //Creacion y lanzamiento de 9 clientes (hilos)
    
    for (int i = 1; i<=9; i++) {
    
    //asignacion de vehiculo ( de 1 a 4, de forma ciclica)
    
    int numeroVehiculo = (i % 4) + 1;
    
    Cliente cliente = new Cliente ( "Cliente" + i, semaforoVehiculos, numeroVehiculo);
    
    cliente.start();
    
    }
    
    }

    
}
