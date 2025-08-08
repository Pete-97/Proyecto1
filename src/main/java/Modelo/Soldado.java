/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * 
 * 
 */
public class Soldado extends Unidad_basica{
    
    private int cercania_y_del_tanque=0;
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @param nueva_cercania 
     */
    public void setCercania_Y_DelTanque(int nueva_cercania){
        cercania_y_del_tanque=nueva_cercania;
    }
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @return 
     */
    public int getCercania_Y_DelTanque(){
        return cercania_y_del_tanque;
    }
    
    private int cercania_x_del_tanque=0;
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @param nueva_cercania 
     */
    public void setCercania_X_DelTanque(int nueva_cercania){
        cercania_x_del_tanque=nueva_cercania;
    }
    
    /**
     * La cercania permite saber que tan cerca esta de un impacto con otra unidad.
     * @return 
     */
    public int getCercania_X_DelTanque(){
        return cercania_x_del_tanque;
    }
    
    /**
     * Constructor bacio.
     * Arriba, derecha, abajo, contador
     */
    public Soldado()
    {
//Las siguientes variables se toman como falsas.
    this.llego_al_final=false;
    this.moviendo_a_la_derecha=false;
    this.moviendo_hacia_abajo=false;
    this.moviendo_hacia_arriba=false;
    //Las sigueinte variable se toma como verdadera
    this.setX(930);
    this.contador=4;
    this.esta_vivo=true;
    }
    
    /**
 * Arriba, derecha, abajo, contador
 * @param nuevo_se_mueve_a_la_derecha
 * @param se_mueve_hacia_arriba
 * @param se_mueve_hacia_abajo 
     * @param nuevo_contador 
 */
public Soldado(boolean nuevo_se_mueve_a_la_derecha, boolean se_mueve_hacia_arriba, boolean se_mueve_hacia_abajo, int nuevo_contador){
    this.moviendo_a_la_derecha=nuevo_se_mueve_a_la_derecha;
    this.moviendo_hacia_abajo=se_mueve_hacia_abajo;
    this.moviendo_hacia_arriba=se_mueve_hacia_arriba;
    this.contador=nuevo_contador;
    //Las sigueinte variable se toma como verdadera
    this.esta_vivo=true;
    //Las siguiente variable se toma como falsa.
    this.llego_al_final=false;
}
@Override
public int getContador() {
    return contador;
}
@Override
public void setContador(int nuevo_contador) {
    this.contador = nuevo_contador;
}

    @Override
    public boolean isLlego_al_final() {
        return llego_al_final;
    }

    @Override
    public void setLlego_al_final(boolean nuevo_llego_al_final) {
        this.llego_al_final = nuevo_llego_al_final;
    }
    
    /**
     *
     * @return
     */
    @Override
    public boolean isMoviendo_hacia_arriba() {
        return moviendo_hacia_arriba;
    }

    /**
     *
     * @param nuevo_rodando_hacia_arriba
     */
    @Override
    public void setMoviendo_hacia_arriba(boolean nuevo_rodando_hacia_arriba) {
        this.moviendo_hacia_arriba = nuevo_rodando_hacia_arriba;
    }

    /**
     *
     * @return
     */
    @Override
    public boolean isMoviendo_hacia_abajo() {
        return moviendo_hacia_abajo;
    }

    /**
     *
     * @param nuevo_rodando_hacia_abajo
     */
    @Override
    public void setMoviendo_hacia_abajo(boolean nuevo_rodando_hacia_abajo) {
        this.moviendo_hacia_abajo = nuevo_rodando_hacia_abajo;
    }

    /**
     *
     * @return
     */
    public boolean isMoviendo_a_la_derecha() {
        return moviendo_a_la_derecha;
    }

    /**
     *
     * @param nuevo_rodando_a_la_derecha
     */
    @Override
    public void setMoviendo_a_la_derecha(boolean nuevo_rodando_a_la_derecha) {
        this.moviendo_a_la_derecha = nuevo_rodando_a_la_derecha;
    }

    @Override
    public boolean isEsta_vivo() {
        return esta_vivo;
    }

    @Override
    public void setEsta_vivo(boolean nuevo_esta_vivo) {
        this.esta_vivo = nuevo_esta_vivo;
    }

    @Override
    public boolean isImpacto() {
        return this.impacto;
    }

    @Override
    public void setImpacto(boolean nuevo_impacto) {
      this.impacto=nuevo_impacto;
    }
}
