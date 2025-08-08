/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import Vista.FrmAmbienteDeGuerra;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 *
 *
 *
 */
public class Tanque extends Unidad_basica {

    /**
     * Variable privada para guardar los puntos.
     */
    private int puntos;
    private Clip sonidoFondo;

    /**
     * Propiedad para los puntos del tanque.
     *
     * @return
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * Propiedad para los puntos del tanque.
     *
     * @param nuevos_puntos
     */
    public void setPuntos(int nuevos_puntos) {
        puntos = nuevos_puntos;
    }

    /**
     * Arriba, derecha, abajo, contador
     */
    public Tanque() {
//Las siguientes variables se toman como falsas.
        this.disparando = false;
        this.llego_al_final = false;
        this.moviendo_a_la_derecha = false;
        this.moviendo_hacia_abajo = false;
        this.moviendo_hacia_arriba = false;
        this.contador = 3;
        //Las sigueinte variable se toma como verdadera
        this.esta_vivo = true;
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

    /**
     *
     * @return
     */
    public boolean isDisparando() {
        return disparando;
    }

    /**
     *
     * @param nuevo_disparando
     */
    public void setDisparando(boolean nuevo_disparando) {
        this.disparando = nuevo_disparando;
    }

    @Override
    public boolean isEsta_vivo() {
        return esta_vivo;
    }

    @Override
    public void setEsta_vivo(boolean nuevo_esta_vivo) {
        this.esta_vivo = nuevo_esta_vivo;
    }
    private boolean disparando = false;

    @Override
    public boolean isImpacto() {
        return this.impacto;
    }

    @Override
    public void setImpacto(boolean nuevo_impacto) {
        this.impacto = nuevo_impacto;
    }

    public static void reproducirSonido(URL ruta) throws Exception {
        Clip sonido = AudioSystem.getClip();
        sonido.open(AudioSystem.getAudioInputStream(ruta));
        if (!sonido.isRunning()) {
            sonido.start();
        }

    }//Fin del metodo reproducirSonido
}
