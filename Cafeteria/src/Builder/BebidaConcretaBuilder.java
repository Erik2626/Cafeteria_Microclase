/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Builder;

import Bebidas.Bebida;

/**
 *
 * @author ESTACION
 */
public class BebidaConcretaBuilder implements BebidaBuilder {
    private String nombre;
    private String base;
    private String tipoLeche;
    private String sabor;
    private boolean tieneHelado;
    
    public BebidaBuilder conNombre(String nombre) {
        this.nombre = nombre;
        return this;
    }
    @Override
    public BebidaBuilder conBase(String base) {
        this.base = base;
        return this;
    }

    @Override
    public BebidaBuilder conTipoLeche(String tipoLeche) {
        this.tipoLeche = tipoLeche;
        return this;
    }

    @Override
    public BebidaBuilder conSabor(String sabor) {
        this.sabor = sabor;
        return this;
    }

    @Override
    public BebidaBuilder conHelado(boolean tieneHelado) {
        this.tieneHelado = tieneHelado;
        return this;
    }

    @Override
    public Bebida build() {
        return new Bebida(nombre, base, tipoLeche, sabor, tieneHelado);
    }
}