/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vista;

import Controlador.Controlador_del_Escenario;
import Modelo.Disparo;
import Modelo.Soldado;
import Modelo.Tanque;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author 50684
 */
public class FrmAmbienteDeGuerra extends javax.swing.JFrame {

    /**
     * Creates new form FrmAmbienteDeGuerra
     */
    
    
     private String nombre_del_jugador = "";
    private Clip sonidoFondo;
    private Clip sonido;

    /**
     * Propiedad de lectura escritura.
     *
     * @return
     */
    public String getNombre_del_jugador() {
        return nombre_del_jugador;
    }

    /**
     * Propiedad de lectura escritura.
     *
     * @param nuevo_nombre
     */
    public void setNombre_del_jugador(String nuevo_nombre) {
        nombre_del_jugador = nuevo_nombre;
        this.setTitle("Juego del tanque con el jugador " + nombre_del_jugador);
    }

    private void impacto_del_tanque() {

        //El tanque y el soldado estan igual de cerca o igual de lejos.
        tanque.setCercaniaX(soldado.getX() - tanque.getX());
        tanque.setCercaniaY(soldado.getY() - tanque.getY());
        //Cercania 2.
        soldado.setCercania_X_DelTanque(tanque.getCercaniaX());
        soldado.setCercania_Y_DelTanque(tanque.getCercaniaY());
        if ((tanque.getCercaniaX() == 0 || (tanque.getCercaniaX() <= 90) && tanque.getCercaniaX() >= 10) && ((tanque.getCercaniaY() <= 70 && tanque.getCercaniaY() >= 0))) {
            this.jLTanque.setVisible(false);
            tanque.setEsta_vivo(false);
            tanque.setMoviendo_a_la_derecha(false);
            tanque.setMoviendo_hacia_abajo(false);
            tanque.setMoviendo_hacia_arriba(false);
            tanque.setImpacto(true);
            tanque.setEsta_vivo(false);
            jLSoldado.setVisible(false);
            soldado.setEsta_vivo(false);

            soldado.setX(930);
            soldado.setY(tanque.getY());//Queda en la misma posicion que el tanque.
            jLSoldado.setLocation(soldado.getX(), soldado.getY());
            jLSoldado.setVisible(false);
//            jLTanque.setLocation(0,-10);
        }
    }

    /**
     * Cuando el disparo choca contra el soldado entonces el soldado muere.
     */
    private void impacto_del_disparo() {
        //El disparo y el soldado estan igual de cerca o igual de lejos.
        disparo.setCercaniaX(disparo.getX() - soldado.getX());
        disparo.setCercaniaY(disparo.getY() - soldado.getY());

        //El disparo y el soldado estan igual de cerca o igual de lejos.
        //Ademas, cargar las propiedades de cercania del soldado permite otras tareas relacionadas con el soldado, si el proyecto lo requiere.
        soldado.setCercaniaX(disparo.getCercaniaX());
        soldado.setCercaniaY(disparo.getCercaniaY());

        if ((disparo.getCercaniaX() == 0 || (disparo.getCercaniaX() <= 50) && disparo.getCercaniaX() > 10) && (disparo.getCercaniaY() == 0 || (disparo.getCercaniaY() <= 90 && disparo.getCercaniaY() > 0))) {//|| jLDisparo.isVisible()==false){// || ((disparo.getX()-50)==(soldado.getX()-50) && ((disparo.getY()-50)==(soldado.getY()-50) ))|| (disparo.getY()+50)==soldado.getY()){
            jLDisparo.setVisible(false);
            soldado.setEsta_vivo(false);
            disparo.setEsta_vivo(false);
//            jLSoldado.setVisible(false);
            soldado.setEsta_vivo(false);
            soldado.setX(930);
            soldado.setY(tanque.getY());//Queda en la misma posicion que el tanque.
            jLSoldado.setLocation(soldado.getX(), soldado.getY());
            tanque.setPuntos(tanque.getPuntos() + 1);//Puntos del tanque por cada unidad destruida.

        }
    }

    /**
     *
     * @return
     */
    public Disparo getDisparo() {
        return disparo;
    }

    /**
     *
     */
    public void Disparar() {
        try {
            reproducirSonido(getClass().getResource("/Sonido/disparo.wav"));
        } catch (Exception ex) {
            Logger.getLogger(FrmAmbienteDeGuerra.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Error de sonido en la tecla espaciadora");
        }

        if (tanque.isDisparando() == false) {
            disparo.setX(tanque.getX() + 70);
            disparo.setY(tanque.getY() + 20);
            this.jLDisparo.setLocation(tanque.getX(), tanque.getY());
            jLDisparo.setVisible(true);
        }
    }

    /**
     *
     * @param nuevo_disparo
     */
    public void setDisparo(Disparo nuevo_disparo) {
        //Inicializando el objeto del class de esta manera se evita perdida de datos, experiencia propia.
        //Esta misma tecnica se debe realizar cuando se obtiene el objeto por medio del get.
        disparo = new Disparo();
        disparo.setContador(nuevo_disparo.getContador());
        disparo.setEsta_vivo(nuevo_disparo.isEsta_vivo());
        disparo.setLlego_al_final(nuevo_disparo.isLlego_al_final());
        disparo.setMoviendo_a_la_derecha(nuevo_disparo.isMoviendo_a_la_derecha());
        disparo.setMoviendo_hacia_abajo(nuevo_disparo.isMoviendo_hacia_abajo());
        disparo.setMoviendo_hacia_arriba(nuevo_disparo.isMoviendo_hacia_arriba());
        disparo.setImpacto(nuevo_disparo.isImpacto());
        disparo.setX(nuevo_disparo.getX());
        disparo.setY(nuevo_disparo.getY());
        if (disparo.isMoviendo_a_la_derecha() == false) {
            jLDisparo.setVisible(true);

        } else {
            jLDisparo.setVisible(false);
        }
    }

    private Disparo disparo = null;

    /**
     *
     */
    public void moviendo_disparo() {
        disparo.setX(disparo.getX() + disparo.getContador());

        if (disparo.getX() <= 931 && disparo.isEsta_vivo() == true) {
            impacto_del_disparo();
            jLDisparo.setLocation(disparo.getX(), disparo.getY());
        } else if (disparo.getX() >= 930 || disparo.isEsta_vivo() == false) {
            System.out.println("disparo.getX()>=930");
            disparo.setImpacto(true);
            disparo.setX(tanque.getX() + 50);
            disparo.setY(tanque.getY());
            jLDisparo.setLocation((tanque.getX() + 50), tanque.getY());
        }

        System.out.println("Disparo en movimiento");
        System.out.println("disparo y " + disparo.getY() + "== soldado y " + soldado.getY() + ", disparo x=" + disparo.getX() + "== soldado x" + soldado.getY());

    }

    /**
     * Variable o campo para el set y get del soldado.
     *
     */
    private Soldado soldado = null;

    /**
     * Permite cargar el estado del soldado.
     *
     * @param nuevo_soldado Recive un objeto Soldado.
     */
    public void setSoldado(Soldado nuevo_soldado) {
        //Inicializando el objeto del class de esta manera se evita perdida de datos, experiencia propia.
        //Esta misma tecnica se debe realizar cuando se obtiene el objeto por medio del get.
        soldado = new Soldado();
        soldado.setContador(nuevo_soldado.getContador());
        soldado.setEsta_vivo(nuevo_soldado.isEsta_vivo());
        soldado.setLlego_al_final(nuevo_soldado.isLlego_al_final());
        soldado.setMoviendo_a_la_derecha(nuevo_soldado.isMoviendo_a_la_derecha());
        soldado.setMoviendo_hacia_abajo(nuevo_soldado.isMoviendo_hacia_abajo());
        soldado.setMoviendo_hacia_arriba(nuevo_soldado.isMoviendo_hacia_arriba());
        soldado.setImpacto(nuevo_soldado.isImpacto());
        soldado.setX(nuevo_soldado.getX());
        soldado.setY(nuevo_soldado.getY());
    }

    /**
     * Permite devolver el estado del soldado.
     *
     * @return Retorna un objeto Soldado cargado con datos.
     */
    public Soldado getSoldado() {

        return soldado;
    }

    /**
     * Variable para el set y get del tanque.
     */
    private Tanque tanque = null;

    /**
     * Permite cargar el estado del tanque.
     *
     * @param nuevo_tanque Recive un objeto tanque.
     */
    public void setTanque(Tanque nuevo_tanque) {
        //Inicializando el objeto del class de esta manera se evita perdida de datos, experiencia propia.
        //Esta misma tecnica se debe realizar cuando se obtiene el objeto por medio del get.
        tanque = new Tanque();
        tanque.setContador(nuevo_tanque.getContador());
        tanque.setDisparando(nuevo_tanque.isDisparando());
        tanque.setEsta_vivo(nuevo_tanque.isEsta_vivo());
        tanque.setLlego_al_final(nuevo_tanque.isLlego_al_final());
        tanque.setMoviendo_a_la_derecha(nuevo_tanque.isMoviendo_a_la_derecha());
        tanque.setMoviendo_hacia_abajo(nuevo_tanque.isMoviendo_hacia_abajo());
        tanque.setMoviendo_hacia_arriba(nuevo_tanque.isMoviendo_hacia_arriba());
        tanque.setImpacto(nuevo_tanque.isImpacto());
        tanque.setX(nuevo_tanque.getX());
        tanque.setY(nuevo_tanque.getY());
        tanque.setPuntos(nuevo_tanque.getPuntos());
    }

    /**
     * Permite devolver el estado del tanque.
     *
     * @return Retorna un objeto tanque cargado con datos.
     */
    public Tanque getTanque() {
        return tanque;
    }

    /**
     *
     */
    public void Explosion_del_disparo() {

        tanque.setDisparando(false);
        System.out.println("Explosion_del_disparo");
        jLDisparo.setLocation(disparo.getX(), disparo.getY());
//            
    }

    /**
     * Permite cambiar la imagen sin afectar la posicion. No es necesario usarlo
     * pero se deja para futuros trabajos.
     *
     * @param direccion
     */
    public void Cambiar_imagen_del_tanque(String direccion) {
        Icon img = null;
//        int x=jLDisparo.getX(),y=jLDisparo.getY();
        switch (direccion) {
            case "abajo":
                img = new ImageIcon(getClass().getResource("/img/TanqueAbajo.gif"));
                break;
            case "derecha":
                img = new ImageIcon(getClass().getResource("/img/Tanque.gif"));
                break;
            case "arriba":
                img = new ImageIcon(getClass().getResource("/img/TanqueArriba.gif"));
                break;
        }

        img.paintIcon(jLTanque, jLTanque.getGraphics(), tanque.getX(), tanque.getY());
        jLTanque.setIcon(img);
        repaint();
        jLTanque.setLocation(tanque.getX(), tanque.getY());
    }

    /**
     *
     */
    public void moviendo_tanque_hacia_abajo() {
        impacto_del_tanque();

//tanque.setX(tanque.getX());//No se actualiza este valor aqui.
        tanque.setY(tanque.getY() + tanque.getContador());
        if (jLTanque.getY() <= 380) {
            jLTanque.setLocation(tanque.getX(), tanque.getY());
//                if(tanque.isDisparando()==false){
//                    jLDisparo.setVisible(false);
//                    this.jLDisparo.setLocation(tanque.getX()+120,tanque.getY());
//                }
        } else {
            tanque.setMoviendo_hacia_abajo(false);
        }
        System.out.println("Rodando hacia abajo\nY=" + jLTanque.getY() + ", x=" + jLTanque.getX());
        System.out.println();
    }

    /**
     *
     */
    public void moviendo_tanque_hacia_arriba() {
        impacto_del_tanque();

        tanque.setY(tanque.getY() - tanque.getContador());
        if (jLTanque.getY() >= -10) {
            jLTanque.setLocation(tanque.getX(), tanque.getY());
        } else {
            tanque.setY(1);
        }
        System.out.println("Rodando hacia arriba\nY=" + jLTanque.getY() + ", x=" + jLTanque.getX());
        System.out.println();

    }

    /**
     *
     */
    public void Explocion_del_soldado() {
        try {
            reproducirSonido(getClass().getResource("/Sonido/explota.wav"));
        } catch (Exception ex) {
            Logger.getLogger(FrmAmbienteDeGuerra.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Error de sonido en la tecla espaciadora");
        }

        jLSoldado.setVisible(false);
        soldado.setX(900);
        soldado.setY(tanque.getY());
        soldado.setEsta_vivo(false);
        jLSoldado.setLocation(soldado.getX(), soldado.getY());
    }

    /**
     *
     */
    public void mover_soldado_a_la_izquierda() {

        soldado.setX(soldado.getX() - soldado.getContador());
        if (jLSoldado.getX() >= 0) {
            jLSoldado.setLocation(soldado.getX(), soldado.getY());
            soldado.setEsta_vivo(true);
            jLSoldado.setVisible(true);

        } else {

            Explocion_del_soldado();
        }
        System.out.println("Y" + jLSoldado.getY());
        System.out.println("x" + jLSoldado.getX());

        System.out.println("Soldado moviendose a la izquierda ");
    }

    /**
     *
     */
    public void moviendo_tanque_a_la_derecha() {
        impacto_del_tanque();

        tanque.setX(tanque.getX() + tanque.getContador());//Se debe realizar la operacion con valores externos.
        //tanque.setY(jLTanque.getY()); La posicin Y no se actualiza aqui.
        if (jLTanque.getX() <= 850) {
            jLTanque.setLocation(tanque.getX(), tanque.getY());
        } else {
            tanque.setLlego_al_final(true);
            try {
                sonidoFondo = AudioSystem.getClip();
                sonidoFondo.open(AudioSystem.getAudioInputStream(getClass().getResource("/Sonido/victoria.wav")));
                sonidoFondo.loop(1);

            } catch (Exception ex) {
                Logger.getLogger(FrmAmbienteDeGuerra.class.getName()).log(Level.SEVERE, null, ex);
                System.out.println("Error en el sonido");
            }
            JOptionPane.showMessageDialog(null, new javax.swing.ImageIcon(getClass().getResource("/img/Explocion.gif")), "Ganaste", 1);

        }
        System.out.println("Rodando hacia la derecha");
        System.out.println("Y=" + jLTanque.getY() + ", x=" + jLTanque.getX());
        System.out.println();
    }

    String Ubicasion_del_tanque = "";
//    HiloJuego hilo;
    private Controlador_del_Escenario controlador = null;

    /**
     * Creates new form FRM_Area_Juego
     */
    
    
    public FrmAmbienteDeGuerra() {
        initComponents();
        nombre_del_jugador = "";
        Ubicasion_del_tanque = "haciaArriba";
        setLocation(100, 100);
        jLTanque.setLocation(0, 100);
        jLDisparo.setVisible(false);
        this.tanque = new Tanque();
        this.soldado = new Soldado();
        this.disparo = new Disparo();
        controlador = new Controlador_del_Escenario(this);
        this.addKeyListener(controlador);
        //Se carga en el constructor, para luego trabajar con los valores originales.
        tanque.setX(0);
        tanque.setY(200);

        //El tanque debe moverse hacia la derecha al inicio. De esta manera se posiciona el disparo en frente al cañon del tanque.
        tanque.setMoviendo_a_la_derecha(true);//El tanque empieza moviendoese.

        jLTanque.setLocation(tanque.getX(), tanque.getY());
//        jLTanque.repaint();
        disparo.setX(100);//El disparo esta delante del tanque pero en modo oculto.
        disparo.setY(200);
        soldado.setX(930);
        soldado.setY(200);
        jLSoldado.setLocation(soldado.getX(), soldado.getY());
    }
    
    
    
    public static void reproducirSonido(URL ruta) throws Exception {
        Clip sonido = AudioSystem.getClip();
        sonido.open(AudioSystem.getAudioInputStream(ruta));
        if (!sonido.isRunning()) {
            sonido.start();
        }

    }//Fin del metodo reproducirSonido

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLTanque = new javax.swing.JLabel();
        jLDisparo = new javax.swing.JLabel();
        jLSoldado = new javax.swing.JLabel();
        jLAmbiente = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLTanque.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Tanque.gif"))); // NOI18N
        getContentPane().add(jLTanque, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, -1, -1));

        jLDisparo.setBackground(new java.awt.Color(255, 51, 255));
        jLDisparo.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        jLDisparo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Explocion.gif"))); // NOI18N
        jLDisparo.setToolTipText("");
        jLDisparo.setOpaque(true);
        getContentPane().add(jLDisparo, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 390, 60, 10));

        jLSoldado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Soldado_robot.png"))); // NOI18N
        getContentPane().add(jLSoldado, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 0, 90, 100));

        jLAmbiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Ambiente de guerra 2.jpg"))); // NOI18N
        getContentPane().add(jLAmbiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 460));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLAmbiente;
    private javax.swing.JLabel jLDisparo;
    private javax.swing.JLabel jLSoldado;
    private javax.swing.JLabel jLTanque;
    // End of variables declaration//GEN-END:variables
}
