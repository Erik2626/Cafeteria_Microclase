/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Builder;

import Bebidas.Bebida;

/**
 *
 * @author ESTACION
 */
public interface BebidaBuilder {
    BebidaBuilder conNombre(String nombre);
    BebidaBuilder conBase(String base);
    BebidaBuilder conTipoLeche(String tipoLeche);
    BebidaBuilder conSabor(String sabor);
    BebidaBuilder conHelado(boolean tieneHelado);
    Bebida build();

}
