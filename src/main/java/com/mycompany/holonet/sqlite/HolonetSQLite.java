/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.holonet.sqlite;

import controlador.HoloNetControl;
import java.util.List;
import ut4.sqlite.modelo.CazaLigero;
import ut4.sqlite.modelo.DestructorEstelar;
import ut4.sqlite.modelo.Planeta;

public class HolonetSQLite {

    public static void main(String[] args) {
        HoloNetControl control = new HoloNetControl();
        System.out.println("==============================================");
        System.out.println("  Sistema HoloNet inicializado correctamente.");
        System.out.println("==============================================\n");

        // -------------------------------------------------------
        // OPERACIÓN 1 — Registrar una nave nueva
        // -------------------------------------------------------
        System.out.println(">>> OP.1: Registrar nueva nave");
        Planeta yavinIV = new Planeta();
        yavinIV.setId(2); // Yavin IV ya existe en la BD con id=2
        CazaLigero nuevoCaza = new CazaLigero("Ala-A Rebelde", "RZ-1", "Estable", yavinIV, 95);
        control.registrarNuevaNave(nuevoCaza);
        System.out.println("  Nave registrada: " + nuevoCaza.getNombre() + "\n");

        // -------------------------------------------------------
        // OPERACIÓN 2 — Actualizar estado de una nave (detached)
        // -------------------------------------------------------
        System.out.println(">>> OP.2: Actualizar estado de nave desconectada");
        // Usamos el caza recién insertado; su id ya fue asignado por Hibernate tras el persist
        nuevoCaza.setEstadoSistema("Mantenimiento");
        control.actualizarEstadoDesconectado(nuevoCaza);
        System.out.println("  Estado actualizado a: " + nuevoCaza.getEstadoSistema() + "\n");

        // -------------------------------------------------------
        // OPERACIÓN 3 — Consultar cazas por potencia mínima
        // -------------------------------------------------------
        System.out.println(">>> OP.3: Cazas con potencia >= 50");
        List<CazaLigero> cazas = control.obtenerCazasPorPotenciaMinima(50);
        for (CazaLigero c : cazas) {
            System.out.println("  " + c);
        }
        System.out.println();

        // -------------------------------------------------------
        // OPERACIÓN 4 — Dar de baja la nave recién creada
        // -------------------------------------------------------
        System.out.println(">>> OP.4: Dar de baja la nave registrada en OP.1");
        boolean eliminada = control.darDeBajaNave(nuevoCaza.getId());
        System.out.println("  Nave eliminada: " + eliminada + "\n");

        System.out.println("==============================================");
        System.out.println("  Sesión HoloNet cerrada.");
        System.out.println("==============================================");
        control.getSessionFactory().close();
    }
}
