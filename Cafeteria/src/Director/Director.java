/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Director;

/**
 *
 * @author ESTACION
 */
import Bebidas.Bebida;
import Builder.BebidaBuilder;
import java.util.Scanner;

public class Director {
    private Scanner scanner = new Scanner(System.in);

    public Bebida prepararChocoTin(BebidaBuilder builder) {
        System.out.println("Preparando ChocoTin");
        String tipoLeche = preguntarTipoLeche();
        return builder
                .conNombre("Chocotin")
                .conBase("leche")
                .conTipoLeche(tipoLeche)
                .conSabor("chocolate")
                .conHelado(true)
                .build();
    }

    public Bebida prepararFrezzberry(BebidaBuilder builder) {
        System.out.println("Preparando Frezzberry");
        return builder
                .conNombre("FrezzBerry")
                .conBase("agua")
                .conSabor("arándano")
                .conHelado(false)
                .build();
    }

    public Bebida prepararBananini(BebidaBuilder builder) {
        System.out.println("Preparando Bananini");
        String tipoLeche = preguntarTipoLeche();
        return builder
                .conNombre("Bananini")
                .conBase("leche")
                .conTipoLeche(tipoLeche)
                .conSabor("banano")
                .conHelado(true)
                .build();
    }

    private String preguntarTipoLeche() {
        System.out.println("¿Qué tipo de leche desea?");
        System.out.println("1. Entera");
        System.out.println("2. Deslactosada");
        System.out.println("3. Almendras");
        System.out.print("Seleccione una opción (1-3): ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer
        switch (opcion) {
            case 1: return "entera";
            case 2: return "deslactosada";
            case 3: return "almendras";
            default:
                System.out.println("Opción inválida, se seleccionó leche entera por defecto.");
                return "entera";
        }
    }
}