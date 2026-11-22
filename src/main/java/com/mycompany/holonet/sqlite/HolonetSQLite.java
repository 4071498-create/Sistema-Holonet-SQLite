/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.holonet.sqlite;
import controlador.HoloNetControl;
import java.util.List;
import ut4.sqlite.modelo.CazaLigero;

/**
 *
 * @author prato
 */

public class HolonetSQLite {

    public static void main(String[] args) {
        HoloNetControl control = new HoloNetControl();
        System.out.println("==============================================");
        System.out.println("Sistema HoloNet inicializado correctamente.");
        System.out.println("==============================================");
        
        // Op. 3 — Consultar cazas con potencia mínima 50
        List<CazaLigero> cazas = control.obtenerCazasPorPotenciaMinima(50);
        System.out.println("Cazas con potencia >= 50:");
        for (CazaLigero c : cazas) {
            System.out.println("  " + c);
        }
        
        control.getSessionFactory().close();
    }
}
