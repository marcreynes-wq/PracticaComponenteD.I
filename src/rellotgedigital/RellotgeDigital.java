/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rellotgedigital;

import java.awt.Font;
import java.util.List;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;


/**
 *
 * @author tabletdenmarc
 */
public class RellotgeDigital extends JPanel {
    
    //Propietats del component
    
    private boolean format24Hores = true;
    private boolean alarmaActivada = false;
    
    private int horaAlarma = 0;
    private int minutAlarma = 0;
    
    private String missatgeAlarma = "Alarma activada.";
    
    //Components visuals
    
    private final JLabel etiquetaHora;
    
    //Timer que actualiza el rellotge cada segon
    
    private final Timer timer;
    
    //Control de l'alarma
    
    private boolean alarmaJaActivada = false;
    private LocalTime ultimaHoraComprovada = null;
    
    //Llista de listeners
    
    private final List<AlarmaListener> listeners = new ArrayList<>();
    
    public RellotgeDigital() {
        
        etiquetaHora = new JLabel();
        etiquetaHora.setHorizontalAlignment(SwingConstants.CENTER);
        
        etiquetaHora.setFont(new Font("Arial", Font.BOLD, 32));
        
        add(etiquetaHora);
        
        actualitzarHora();
        
        timer = new Timer(1000, e -> actualitzarHora());
        
        timer.start();
    }
    
    private void actualitzarHora() {
        
        LocalTime ara = LocalTime.now();
        
        DateTimeFormatter format;
        
        if (format24Hores) {
            format = DateTimeFormatter.ofPattern("HH:mm:ss");
            
        } else {
            
            format = DateTimeFormatter.ofPattern("hh:mm:ss a");
            
        }
        
        etiquetaHora.setText(ara.format(format));
        
        comprovarAlarma(ara);
    }
    
    private void comprovarAlarma(LocalTime ara) {
        
        if (!alarmaActivada) {
            
            alarmaJaActivada = false;
            ultimaHoraComprovada = ara;
            
            return;
        }
        boolean coincideix = 
                ara.getHour() == horaAlarma
                && ara.getMinute() == minutAlarma;
        
        boolean nouMinut =
                ultimaHoraComprovada == null
                || !coincideix
                || ultimaHoraComprovada.getHour() != horaAlarma
                || ultimaHoraComprovada.getMinute() != minutAlarma;
        
        if (coincideix && nouMinut && !alarmaJaActivada) {
            
            alarmaJaActivada = true;
            
            generarEsdeveniment();
        }
        
        if (!coincideix) {
            
            alarmaJaActivada = false;
        }
        
        ultimaHoraComprovada = ara;
    }
    
    private void generarEsdeveniment() {
        
        AlarmaEvent event = new AlarmaEvent(this, missatgeAlarma);
        
        for (AlarmaListener listener: listeners) {
            
            listener.alarmaActivada(event);
        }
    }
    
    //Mètodes per afegir i eliminaar listeners
    
    public void addAlarmaListener(AlarmaListener listener) {
        
        listeners.add(listener);
    }
    
    public void removeAlarmaListener(AlarmaListener listener) {
        
        listeners.remove(listener);
    }
    
    //Getters i setters de les propietats
    
    public boolean isFormat24Hores() {
        return format24Hores;
    }
    
    public void setFormat24Hores(boolean format24Hores) {
        
        this.format24Hores = format24Hores;
        actualitzarHora();
    }
    
    public boolean isAlarmaActivada() {
        return alarmaActivada;
    }
    
    public void setAlarmaActivada(boolean alarmaActivada) {
        
        this.alarmaActivada = alarmaActivada;
        alarmaJaActivada = false;
    }
    
    public int getHoraAlarma() {
        return horaAlarma;
    }
    
    public void setHoraAlarma(int horaAlarma) {
        
        if (horaAlarma < 0 || horaAlarma > 23) {
            
            throw new IllegalArgumentException("L'hora ha d'estar entre 0 i 23");
        }
        
        this.horaAlarma = horaAlarma;
        
        alarmaActivada = false;
    }
    
    public int getMinutAlarma() {
        return minutAlarma;
    }
    
    public void setMinutAlarma(int minutAlarma) {
        
        if (minutAlarma < 0 || minutAlarma > 59) {
            
            throw new IllegalArgumentException("El minut ha d'estar entre 0 i 59");
        }
        
        this.minutAlarma = minutAlarma;
        
        alarmaJaActivada = false;
    }
    
    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }
    
    public void setMissatgeAlarma(String missatgeAlarma) {
        
        this.missatgeAlarma = missatgeAlarma;
    }
    
    //Alliberar el Timer si es necessita
    
    public void aturarRellotge() {
        
        timer.stop();
    }
    
    public void iniciarRellotge() {
        
        timer.start();
    }
}
