/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bebidas;

/**
 *
 * @author ESTACION
 */
public class Bebida {
    private String nombre;
    private String base;
    private String sabor;
    private boolean helado;
    
    public Bebida(String nombre, String base, String sabor, String sabor1, boolean helado) {
        this.nombre = nombre;
        this.base = base;
        this.sabor = sabor;
        this.helado = helado;
    }
    
    public void mostrarResumen() {
        System.out.println("---- Resumen de la bebida ----");
        System.out.println("Nombre   : " + nombre);
        System.out.println("Base   : " + base);
        System.out.println("Sabor  : " + sabor);
        System.out.println("Helado : " + (helado ? "Sí" : "No"));
        System.out.println("--------------------------------");
    }
}
