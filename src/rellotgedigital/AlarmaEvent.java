/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rellotgedigital;

import java.util.EventObject;

/**
 *
 * @author tabletdenmarc
 */
public class AlarmaEvent extends EventObject {
    
    private final String missatge;
    
    public AlarmaEvent(Object source, String missatge) {
        super(source);
        this.missatge = missatge;
    }
    
    public String getMissatge() {
        return missatge;
    }
}
