/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controlador;

/**
 *
 * Clase para los hilos de movimientos.
 * Cambios:
 * - Se elimina la recursión (this.run()) y se usa un bucle controlado.
 * - Se agrega una bandera 'running' y el método seguro stopHilo().
 */
public abstract class Controlador_de_hilos extends Thread {

    /**
     * Bandera para controlar el ciclo del hilo.
     */
    private volatile boolean running = true;

    /**
     * Cuando se llama a esa variable (campo) se considera que la unidad está en movimiento.
     */
    private boolean El_tanque_se_mueve = true;

    /**
     * Procedimiento a modo de evento para realizar tareas con la unidad tanque.
     * @param Se_mueve
     */
    public abstract void Evento_Mover_tanque(boolean Se_mueve);

    /**
     * Cuando se llama a esa variable (campo) se considera que la unidad está en movimiento.
     */
    private boolean El_soldado_se_mueve = true;

    /**
     * Procedimiento a modo de evento para realizar tareas con la unidad soldado.
     * @param Se_mueve
     */
    public abstract void Evento_El_soldado_se_mueve(boolean Se_mueve);

    /**
     * Cuando se llama a esa variable (campo) se considera que la unidad está en movimiento.
     */
    private boolean El_disparo_se_mueve = true;

    /**
     * Procedimiento a modo de evento para realizar tareas con la unidad disparo.
     * @param Se_mueve
     */
    public abstract void Evento_El_disparo_se_mueve(boolean Se_mueve);

    /**
     * Detiene el hilo de forma segura.
     */
    public void stopHilo() {
        running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        while (running) {

            if (El_tanque_se_mueve) {
                Evento_Mover_tanque(true);
            }

            if (El_soldado_se_mueve) {
                Evento_El_soldado_se_mueve(true);
            }

            if (El_disparo_se_mueve) {
                Evento_El_disparo_se_mueve(true);
            }

            // Cantidad de milisegundos de descanso.
            try {
                sleep(20);
            } catch (InterruptedException ex) {
                if (!running) {
                    return; // salir limpio si nos detuvieron
                }
                // si sigue en running, continuar el bucle
            }
        }
    }

    // --- (Opcionales) Getters/Setters por si quieres pausar movimientos individuales ---

    public void setEl_tanque_se_mueve(boolean valor) { this.El_tanque_se_mueve = valor; }
    public void setEl_soldado_se_mueve(boolean valor) { this.El_soldado_se_mueve = valor; }
    public void setEl_disparo_se_mueve(boolean valor) { this.El_disparo_se_mueve = valor; }

    public boolean isEl_tanque_se_mueve() { return El_tanque_se_mueve; }
    public boolean isEl_soldado_se_mueve() { return El_soldado_se_mueve; }
    public boolean isEl_disparo_se_mueve() { return El_disparo_se_mueve; }
}
