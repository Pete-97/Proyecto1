/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;



/**
 *
 * Clase base para crear las unidades.
 */
public abstract class Unidad_basica {
    
    /**
     *
     * @return
     */
    public abstract boolean isMoviendo_a_la_derecha();
    
    private int cercania_y=0;
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @param nueva_cercania 
     */
    public void setCercaniaY(int nueva_cercania){
        cercania_y=nueva_cercania;
    }
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @return 
     */
    public int getCercaniaY(){
        return cercania_y;
    }
    
    private int cercania_x=0;
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @param nueva_cercania 
     */
    public void setCercaniaX(int nueva_cercania){
        cercania_x=nueva_cercania;
    }
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @return 
     */
    public int getCercaniaX(){
        return cercania_x;
    }
    
    private int x=0; private int y=0;

    /**
     * Obtiene si se ha impactado o no.
     * Permite establecer si se ha impactado, en este programa si una imagen oculta o se sobrepone a otra.
     * @return 
     */
    public abstract boolean isImpacto() ;

    /**
     * Permite establecer si se ha impactado, en este programa si una imagen oculta o se sobrepone a otra.
     * @param nuevo_impacto 
     */
    public abstract void setImpacto(boolean nuevo_impacto);
    
    /**
     *
     */
    protected boolean impacto=false;

    /**
     *
     */
    protected int contador = 0;

    /**
     *
     */
    protected boolean llego_al_final = false;

    /**
     *
     */
    protected boolean moviendo_hacia_arriba = false;

    /**
     *
     */
    protected boolean moviendo_hacia_abajo = false;

    /**
     *
     */
    protected boolean moviendo_a_la_derecha = false;

    /**
     *
     */
    protected boolean esta_vivo = false;

    /**
     *
     */
    public Unidad_basica() {
    }

    /**
     * Permite llegar el conteo de la ruta del tanque.
     * @return Retorna el valor de conteo.
     */
    public abstract int getContador();

    /**
     * Permite llegar el conteo de la ruta del tanque.
     * @param nuevo_contador Un valor de conteo que se actualiza en un bucle.
     */
    public abstract void setContador(int nuevo_contador);

    /**
     * Llega al final del escenario.
     * @return 
     */
    public abstract boolean isLlego_al_final();

    /**
     * Llega al final del escenario.
     * @param nuevo_llego_al_final 
     */
    public abstract void setLlego_al_final(boolean nuevo_llego_al_final);

    /**
     *
     * @return
     */
    public abstract boolean isMoviendo_hacia_arriba();

    /**
     *
     * @param nuevo_rodando_hacia_arriba
     */
    public abstract void setMoviendo_hacia_arriba(boolean nuevo_rodando_hacia_arriba);

    /**
     *
     * @return
     */
    public abstract boolean isMoviendo_hacia_abajo();

    /**
     *
     * @param nuevo_rodando_hacia_abajo
     */
    public abstract void setMoviendo_hacia_abajo(boolean nuevo_rodando_hacia_abajo);

    /**
     *
     * @param nuevo_rodando_a_la_derecha
     */
    public abstract void setMoviendo_a_la_derecha(boolean nuevo_rodando_a_la_derecha);

    /**
     * Si la unidad choca contra su enemigo muere y destrulle a su enemigo al mismo tiempo.
     * @return 
     */
    public abstract boolean isEsta_vivo();

    /**
     * Si la unidad choca contra su enemigo muere y destrulle a su enemigo al mismo tiempo.
     * @param nuevo_esta_vivo 
     */
    public abstract void setEsta_vivo(boolean nuevo_esta_vivo);

    /**
     *
     * @return
     */
    public int getX() {
        return x;
    }

    /**
     *
     * @param nuevo_x
     */
    public void setX(int nuevo_x) {
        this.x = nuevo_x;
    }

    /**
     *
     * @return
     */
    public int getY() {
        return y;
    }

    /**
     *
     * @param nuevo_y
     */
    public void setY(int nuevo_y) {
        this.y = nuevo_y;
    }
    
}
