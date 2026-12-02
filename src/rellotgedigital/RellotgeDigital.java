/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rellotgedigital;

import java.awt.Font;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.JPanel;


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
    
    
}
