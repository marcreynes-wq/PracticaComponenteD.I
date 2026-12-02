/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package rellotgedigital;


import java.util.EventListener;

/**
 *
 * @author tabletdenmarc
 */
public interface AlarmaListener extends EventListener{
    
    void alarmaActivada(AlarmaEvent event);
    
}
