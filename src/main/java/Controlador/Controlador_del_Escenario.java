/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

import javax.swing.SwingUtilities;
import java.net.URL;
//import Vistas.FrmEscenario;
import Modelo.Disparo;
import Modelo.Soldado;
import Modelo.Tanque;
import Vista.FrmAmbienteDeGuerra;
import Vista.FrmEstadisticas_del_juego;
import java.awt.event.KeyAdapter;

import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *960 x 639
 * Este class se carga con frm.addKeyListener(Controlador_del_Escenario);
 */
public class Controlador_del_Escenario extends KeyAdapter {

    // Evita que la ventana de estadísticas se abra múltiples veces
    private boolean estadisticasMostradas = false;

    private Tanque tanque = null;
    private Soldado soldado = null;
    private Disparo disparo = null;

    private FrmAmbienteDeGuerra Escenario = null;

    private Hilo_de_acciones hilo_de_acciones = null;

    /**
     *
     */
    public Controlador_del_Escenario() {
        //FrmAmbienteDeGuerra=new FrmAmbienteDeGuerra(); //Opcionalmente se puede activar esta linea pero antes debe someterse a pruevas (depuracion), por si causa problemas.
    }

    /**
     *
     * @param nuevo_escenario
     */
    public Controlador_del_Escenario(FrmAmbienteDeGuerra nuevo_escenario) {
        this.Escenario = nuevo_escenario;
        hilo_de_acciones = new Hilo_de_acciones();
        hilo_de_acciones.start();
    }

    /**
     * Evento del teclado.
     * @param evt La tecla que se precione en el teclado.
     */
    @Override
    public void keyPressed(java.awt.event.KeyEvent evt) {
        //formKeyPressed(evt);
        System.out.println("Valor " + evt.getKeyCode() + ", letra " + evt.getKeyChar());

        switch (evt.getKeyCode()) {
            case 38:
                //Avanzar Arriba
                this.Tecla_movimiento_arriba();
                break;
            case 39:
                //Avanzar derecha
                //El tanque no lo usa.
                this.Tecla_movimiento_derecho();
                break;
            case 37:
                //avanzar izquierda
                //No lo necesita el tanque.
                break;
            case 40:
                //avanzar abajo
                this.Tecla_movimiento_abajo();
                break;
            case 32:
                //Tecla espaciador, disparar
                this.Tecla_de_disparo();
                break;
            case 27:
                //tecla escape, detener hilo de forma segura
                if (hilo_de_acciones != null) {
                    hilo_de_acciones.stopHilo();
                }
                break;
        }
    }

    /**
     * Procedimiento donde se almacena el codigo para las acciones de la tecla.
     * Se usan procedimientos porque facilita la depuracion, la comprecion y orden del codigo.
     * Facilita encontrar expecificamente para que del que.
     */
    private void Tecla_de_disparo() {

        try {
            //reproducir sonido
            FrmAmbienteDeGuerra.reproducirSonido(getClass().getResource("/img/Disparo_pesado.wav.wav"));
        } catch (Exception ex) {
//          JOptionPane.showMessageDialog(null,ex.getLocalizedMessage());
        }

        //Tecla espaciador, disparar
        disparo = Escenario.getDisparo();
        disparo.setImpacto(false);
        disparo.setEsta_vivo(true);
        disparo.setMoviendo_a_la_derecha(true);
        Escenario.setDisparo(disparo);
        Escenario.Disparar();
        tanque = Escenario.getTanque();
        tanque.setDisparando(true);
        Escenario.setTanque(tanque);
    }

    /**
     * Procedimiento donde se almacena el codigo para las acciones de la tecla.
     * Se usan procedimientos porque facilita la depuracion, la comprecion y orden del codigo.
     * Facilita encontrar expecificamente para que del que.
     */
    private void Tecla_movimiento_derecho() {
        tanque = Escenario.getTanque();
        tanque.setDisparando(false);
        tanque.setMoviendo_hacia_abajo(false);
        tanque.setMoviendo_hacia_arriba(false);
        tanque.setMoviendo_a_la_derecha(true);
        Escenario.setTanque(tanque);
    }

    /**
     * Procedimiento donde se almacena el codigo para las acciones de la tecla.
     * Se usan procedimientos porque facilita la depuracion, la comprecion y orden del codigo.
     * Facilita encontrar expecificamente para que del que.
     */
    private void Tecla_movimiento_abajo() {
        tanque = Escenario.getTanque();

        tanque.setMoviendo_hacia_abajo(true);
        tanque.setDisparando(false);
        tanque.setMoviendo_a_la_derecha(false);
        tanque.setMoviendo_hacia_arriba(false);
        Escenario.setTanque(tanque);
    }

    /**
     * Procedimiento donde se almacena el codigo para las acciones de la tecla.
     * Se usan procedimientos porque facilita la depuracion, la comprecion y orden del codigo.
     * Facilita encontrar expecificamente para que del que.
     */
    private void Tecla_movimiento_arriba() {
        tanque = Escenario.getTanque();
        tanque.setDisparando(false);
        tanque.setMoviendo_a_la_derecha(false);
        tanque.setMoviendo_hacia_abajo(false);
        tanque.setMoviendo_hacia_arriba(true);
        Escenario.setTanque(tanque);
    }

    /**
     *
     */
    public class Hilo_de_acciones extends Controlador_de_hilos {

        private FrmEstadisticas_del_juego Estadisticas = null;
        private String csv_location;

        @Override
        public void Evento_Mover_tanque(boolean Se_mueve) {
            try {
                if (Escenario.getTanque().isEsta_vivo() == true) {
                    Se_mueve = true;

                    if (Escenario.getTanque().isImpacto() == true) {
                        //Cargando explocion.
                        Se_mueve = false;
                        tanque = Escenario.getTanque();
                        tanque.setEsta_vivo(false);
                        tanque.setMoviendo_a_la_derecha(false);
                        tanque.setMoviendo_hacia_abajo(false);
                        tanque.setMoviendo_hacia_arriba(false);
                        Escenario.setTanque(tanque);

                        // Mostrar estadísticas (solo una vez) y en EDT
                        if (!estadisticasMostradas) {
                            estadisticasMostradas = true;

                            Estadisticas = new FrmEstadisticas_del_juego(csv_location);
                            Estadisticas.setTanque(tanque);
                            Estadisticas.setNombre_del_jugador(Escenario.getNombre_del_jugador());

                            SwingUtilities.invokeLater(() -> {
                                Estadisticas.setVisible(true);
                                Escenario.setVisible(false);
                            });

                            // detener hilo de forma segura
                            this.stopHilo();
                        }
                    }

                    if (Escenario.getTanque().isMoviendo_a_la_derecha() == true) {
                        Escenario.moviendo_tanque_a_la_derecha();
                    }

                    if (Escenario.getTanque().isMoviendo_hacia_abajo() == true) {
                        Escenario.moviendo_tanque_hacia_abajo();
                    }

                    if (Escenario.getTanque().isMoviendo_hacia_arriba() == true) {
                        Escenario.moviendo_tanque_hacia_arriba();
                    }

                    if (Escenario.getTanque().isLlego_al_final() == true) {
                        // Termina el juego como ganador.
                        Se_mueve = false;
                        tanque = Escenario.getTanque();
                        tanque.setMoviendo_a_la_derecha(false);
                        tanque.setMoviendo_hacia_abajo(false);
                        tanque.setMoviendo_hacia_arriba(false);
                        Escenario.setTanque(tanque);

                        // Mostrar estadísticas (solo una vez) y en EDT
                        if (!estadisticasMostradas) {
                            estadisticasMostradas = true;

                            Estadisticas = new FrmEstadisticas_del_juego(csv_location);
                            Estadisticas.setTanque(tanque);
                            Estadisticas.setNombre_del_jugador(Escenario.getNombre_del_jugador());

                            SwingUtilities.invokeLater(() -> {
                                Estadisticas.setVisible(true);
                                Escenario.setVisible(false);
                            });

                            this.stopHilo();
                        }
                    }
                } else {
                    //Se le carga una imagen de explosion.
                    Se_mueve = false;

                    tanque = Escenario.getTanque();
                    tanque.setEsta_vivo(false);
                    tanque.setMoviendo_a_la_derecha(false);
                    tanque.setMoviendo_hacia_abajo(false);
                    tanque.setMoviendo_hacia_arriba(false);
                    Escenario.setTanque(tanque);

                    // Mostrar estadísticas (solo una vez) y en EDT
                    if (!estadisticasMostradas) {
                        estadisticasMostradas = true;

                        Estadisticas = new FrmEstadisticas_del_juego(csv_location);
                        Estadisticas.setTanque(tanque);
                        Estadisticas.setNombre_del_jugador(Escenario.getNombre_del_jugador());

                        SwingUtilities.invokeLater(() -> {
                            Estadisticas.setVisible(true);
                            Escenario.setVisible(false);
                        });

                        this.stopHilo();
                    }
                }
            } catch (Exception ex) {
                //Todavia no se ha cargado el tanque.
            }
        }

        /**
         * Permite hacer que el soldado aparesca unos momentos despues.
         */
        private int espera_del_soldado = 3;

        @Override
        public void Evento_El_soldado_se_mueve(boolean Se_mueve) {
            try {
                espera_del_soldado -= 1;
                //Evita que los numeros vallan aumentando en negativo. (Se evita un desbordamiento de pila).
                if (espera_del_soldado <= 0) {
                    espera_del_soldado = 0;
                }

                if (espera_del_soldado <= 0) {
                    if (Escenario.getSoldado().isEsta_vivo() == true) {
                        espera_del_soldado = 0;
                        Se_mueve = true;
                        //No es necesario un condicional para mover el soldado a la izquierda.
                        Escenario.mover_soldado_a_la_izquierda();
                        soldado = Escenario.getSoldado();
                        if (Escenario.getSoldado().isImpacto() == true) {
                            //Cargando explocion.
                        }

                        if (Escenario.getSoldado().isMoviendo_a_la_derecha() == true) {
                            //El soldado no se mueve a la derecha.
                        }

                        if (Escenario.getSoldado().isMoviendo_hacia_abajo() == true) {
                            //El soldado aparese en la misma pocision Y que el tanque.
                        }

                        if (Escenario.getSoldado().isMoviendo_hacia_arriba() == true) {
                            //El soldado aparese en la misma pocision Y que el tanque.
                        }

                        if (Escenario.getSoldado().isLlego_al_final() == true) {
                            soldado.setEsta_vivo(false);
                            soldado.setX(930);
                            Escenario.Explocion_del_soldado();
                            Escenario.setSoldado(soldado);
                            espera_del_soldado = 3;
                            //El soldado desaparece simplemente y aparese uno nuevo para atacar al tanque.
                        }
                    } else {
                        soldado.setEsta_vivo(false);
                        soldado.setX(930);
                        Escenario.Explocion_del_soldado();
                        Escenario.setSoldado(soldado);
                        espera_del_soldado = 100;
                        //Indica que el soldado ha impactado contra el tanque. o ha llegado al final.
                    }
                }
            } catch (Exception ex) {
                //No se ha cargado el soldado.
            }
            soldado = Escenario.getSoldado();
            soldado.setEsta_vivo(true);
            Escenario.setSoldado(soldado);
        }

        @Override
        public void Evento_El_disparo_se_mueve(boolean Se_mueve) {
            try {
                if (Escenario.getDisparo().isEsta_vivo() == true) {
                    Se_mueve = true;
                    if (Escenario.getDisparo().isMoviendo_a_la_derecha() == true) {
                        Escenario.moviendo_disparo();
                    }

                    //Explota
                    if (Escenario.getDisparo().isImpacto() == true) {
                        //Cargando explocion.
                        disparo = Escenario.getDisparo();
                        disparo.setEsta_vivo(false);
                        disparo.setLlego_al_final(true);
                        disparo.setImpacto(true);
                        Escenario.Explosion_del_disparo();
                        Escenario.setDisparo(disparo);

                        tanque.setDisparando(false);
                        Escenario.setTanque(tanque);
                    }
                }
            } catch (Exception ex) {
                // manejo silencioso
            }
        }
    }
}
