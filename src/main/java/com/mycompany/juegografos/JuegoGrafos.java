package com.mycompany.juegografos;

import javax.swing.*;

/**
 * Proyecto: Pathfinding A* - Teoría de Grafos
 * Autor: Emilio Curbata
 * Asignatura: Técnicas de Programación 3
 */

public class JuegoGrafos extends JFrame {
    
    public JuegoGrafos() {
        setTitle("Proyecto Grafos - Pathfinding A*");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Agregamos el panel que contiene la lógica y los gráficos
        add(new PanelJuego());
        
        pack(); // Ajusta la ventana al tamaño del panel
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Garantiza que la interfaz gráfica se ejecute en el hilo correcto de Swing
        SwingUtilities.invokeLater(() -> new JuegoGrafos());
    }
}