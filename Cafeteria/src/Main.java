/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ESTACION
 */
import Bebidas.Bebida;
import Builder.BebidaBuilder;
import Builder.BebidaConcretaBuilder;
import Director.Director;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Director director = new Director();

        System.out.println("Bienvenido a Starbiks ☕");
        System.out.println("Seleccione una bebida para preparar:");
        System.out.println("1. ChocoTin");
        System.out.println("2. Frezzberry");
        System.out.println("3. Bananini");
        System.out.print("Ingrese su opción (1-3): ");
        int opcion = scanner.nextInt();

        BebidaBuilder builder = new BebidaConcretaBuilder();
        Bebida bebida = null;

        switch (opcion) {
            case 1:
                bebida = director.prepararChocoTin(builder);
                break;
            case 2:
                bebida = director.prepararFrezzberry(builder);
                break;
            case 3:
                bebida = director.prepararBananini(builder);
                break;
            default:
                System.out.println("Opción inválida.");
                System.exit(0);
        }

        System.out.println();
        System.out.println(bebida);
    }
}

