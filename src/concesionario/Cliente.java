/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionario;

import java.util.concurrent.Semaphore;

/**
 * Clase Cliente
 * Representa a un cliente que quiere probar un vehiculo
 * Cada cliente se ejecuta como un hilo independiente
 */
public class Cliente extends Thread {
    
    private String nombre;
    private Semaphore semaforo;
    private int numeroVehiculo;
    
    /**
     * Constructor del Cliente
     * el semaforo controla el acceso a los vehiculos
     * numeroVehiculo es el identificador del vehiculo
     */
    
    
    public Cliente (String nombre, Semaphore semaforo, int numeroVehiculo) {
    
        this.nombre = nombre;
        this.semaforo = semaforo;
        this.numeroVehiculo = numeroVehiculo;
    }
    
    /**
     * el metodo run es el que se ejecuta al iniciar el hilo
     * con esto le decimos "Oye, este método run() es una versión nueva del run() que ya existe en Thread"
     */
    
    @Override
    public void run(){
        
        try {
        
            //EL cliente va a solicitar permuso para el uso del vehiculo
            semaforo.acquire();
            
            //Con esto lanzamos un mensaje para indicar cuando comienza a probar el vehiculo
            System.out.println(nombre + "   Probando el vehiculo   " + numeroVehiculo);
            
            //Simulamos el tiempo de prueba del vehiculo
            Thread.sleep(2000);
            
            //Mensaje para cuando termina de usar el vehiculo
            System.out.println(nombre + "   el cliente ha termiando de usar el vehiculo  " + numeroVehiculo);
            
        }catch (InterruptedException e) {
            System.out.println(nombre + " interrupcion ");
        } finally {
        //libera el vehiculo para que otro cliente lo use
        semaforo.release();
        }
        
    }
    
}
