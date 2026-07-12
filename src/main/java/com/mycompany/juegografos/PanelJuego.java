package com.mycompany.juegografos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Proyecto: Pathfinding A* - Teoría de Grafos
 * Autor: Emilio Curbata
 * Asignatura: Técnicas de Programación 3
 */
public class PanelJuego extends JPanel implements ActionListener, KeyListener {
    
    final int columnas = 20;
    final int filas = 15;
    final int tamanoCelda = 40;
    
    Nodo[][] matriz = new Nodo[columnas][filas];
    Nodo jugador, enemigo;
    ArrayList<Nodo> rutaEncontrada = new ArrayList<>();
    
    // Obstáculo móvil
    Nodo obstaculoMovil;
    int direccionObstaculo = 1; // 1 para abajo, -1 para arriba
    
    Timer timerJuego;
    
    public PanelJuego() {
        setPreferredSize(new Dimension(columnas * tamanoCelda, filas * tamanoCelda));
        setBackground(Color.DARK_GRAY);
        addKeyListener(this);
        setFocusable(true);
        
        inicializarGrafo();
        
        // Posiciones iniciales
        jugador = matriz[2][7];
        enemigo = matriz[17][7];
        
        // Configurar obstáculo móvil
        obstaculoMovil = matriz[10][7];
        obstaculoMovil.esObstaculo = true;
        
        // Configurar algunos obstáculos estáticos para hacer el mapa más interesante
        matriz[10][4].esObstaculo = true;
        matriz[10][5].esObstaculo = true;
        matriz[10][9].esObstaculo = true;
        matriz[10][10].esObstaculo = true;
        matriz[9][10].esObstaculo = true;
        matriz[11][4].esObstaculo = true;
        
        // Bucle principal del juego (se ejecuta cada 300ms)
        timerJuego = new Timer(300, this);
        timerJuego.start();
    }
    
    // Inicializa todos los vértices del grafo
    private void inicializarGrafo() {
        for (int i = 0; i < columnas; i++) {
            for (int j = 0; j < filas; j++) {
                matriz[i][j] = new Nodo(i, j);
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        actualizarObstaculoMovil();
        encontrarRutaAEstrella(enemigo, jugador);
        moverEnemigo();
        repaint(); // Actualiza la interfaz gráfica
    }
    
    // Lógica del obstáculo móvil
    private void actualizarObstaculoMovil() {
        obstaculoMovil.esObstaculo = false; // Limpia la posición actual
        
        int nuevaFila = obstaculoMovil.fila + direccionObstaculo;
        // Cambia de dirección si toca los bordes
        if (nuevaFila < 2 || nuevaFila > filas - 3) {
            direccionObstaculo *= -1;
            nuevaFila = obstaculoMovil.fila + direccionObstaculo;
        }
        
        obstaculoMovil = matriz[obstaculoMovil.col][nuevaFila];
        obstaculoMovil.esObstaculo = true; // Establece la nueva posición
    }
    
    // Implementación del Algoritmo A*
    private void encontrarRutaAEstrella(Nodo inicio, Nodo objetivo) {
        // Reiniciar datos de los nodos para una nueva búsqueda
        for (int i = 0; i < columnas; i++) {
            for (int j = 0; j < filas; j++) {
                matriz[i][j].costoG = 0;
                matriz[i][j].costoH = 0;
                matriz[i][j].costoF = 0;
                matriz[i][j].padre = null;
            }
        }
        
        ArrayList<Nodo> listaAbierta = new ArrayList<>();
        ArrayList<Nodo> listaCerrada = new ArrayList<>();
        
        listaAbierta.add(inicio);
        
        while (!listaAbierta.isEmpty()) {
            Nodo actual = listaAbierta.get(0);
            
            // Buscar el nodo con el menor costo F
            for (int i = 1; i < listaAbierta.size(); i++) {
                if (listaAbierta.get(i).costoF < actual.costoF || 
                   (listaAbierta.get(i).costoF == actual.costoF && listaAbierta.get(i).costoH < actual.costoH)) {
                    actual = listaAbierta.get(i);
                }
            }
            
            listaAbierta.remove(actual);
            listaCerrada.add(actual);
            
            // Si llegamos al objetivo, reconstruimos el camino
            if (actual == objetivo) {
                reconstruirRuta(inicio, objetivo);
                return;
            }
            
            // Evaluar los vértices adyacentes (vecinos)
            for (Nodo vecino : obtenerVecinos(actual)) {
                if (vecino.esObstaculo || listaCerrada.contains(vecino)) {
                    continue;
                }
                
                int nuevoCostoMovimiento = actual.costoG + 10; // 10 es el peso por movernos a una celda adyacente
                if (nuevoCostoMovimiento < vecino.costoG || !listaAbierta.contains(vecino)) {
                    vecino.costoG = nuevoCostoMovimiento;
                    vecino.costoH = calcularHeuristica(vecino, objetivo);
                    vecino.costoF = vecino.costoG + vecino.costoH;
                    vecino.padre = actual; // Guardar el rastro para reconstruir el camino
                    
                    if (!listaAbierta.contains(vecino)) {
                        listaAbierta.add(vecino);
                    }
                }
            }
        }
        rutaEncontrada.clear(); // No se encontró camino posible
    }
    
    // Calcula la distancia Manhattan entre dos nodos (heurística para cuadrículas)
    private int calcularHeuristica(Nodo a, Nodo b) {
        return Math.abs(a.col - b.col) * 10 + Math.abs(a.fila - b.fila) * 10;
    }
    
    // Obtiene las aristas válidas (arriba, abajo, izquierda, derecha)
    private ArrayList<Nodo> obtenerVecinos(Nodo nodo) {
        ArrayList<Nodo> vecinos = new ArrayList<>();
        if (nodo.col - 1 >= 0) vecinos.add(matriz[nodo.col - 1][nodo.fila]); // Izquierda
        if (nodo.col + 1 < columnas) vecinos.add(matriz[nodo.col + 1][nodo.fila]); // Derecha
        if (nodo.fila - 1 >= 0) vecinos.add(matriz[nodo.col][nodo.fila - 1]); // Arriba
        if (nodo.fila + 1 < filas) vecinos.add(matriz[nodo.col][nodo.fila + 1]); // Abajo
        return vecinos;
    }
    
    // Reconstruye el camino desde el objetivo hasta el inicio usando los padres
    private void reconstruirRuta(Nodo inicio, Nodo objetivo) {
        rutaEncontrada.clear();
        Nodo actual = objetivo;
        while (actual != inicio) {
            rutaEncontrada.add(actual);
            actual = actual.padre;
        }
        Collections.reverse(rutaEncontrada);
    }
    
    // Actualiza la posición del enemigo siguiendo la ruta calculada
    private void moverEnemigo() {
        if (!rutaEncontrada.isEmpty()) {
            Nodo siguientePaso = rutaEncontrada.get(0);
            if (siguientePaso != jugador) { // Evita sobreponerse exactamente al jugador de inmediato
                enemigo = siguientePaso;
            }
        }
    }
    
    // Eventos del teclado para mover al jugador
    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        int nuevaCol = jugador.col;
        int nuevaFila = jugador.fila;
        
        if (codigo == KeyEvent.VK_UP) nuevaFila--;
        if (codigo == KeyEvent.VK_DOWN) nuevaFila++;
        if (codigo == KeyEvent.VK_LEFT) nuevaCol--;
        if (codigo == KeyEvent.VK_RIGHT) nuevaCol++;
        
        // Validación de límites de la ventana y obstáculos
        if (nuevaCol >= 0 && nuevaCol < columnas && nuevaFila >= 0 && nuevaFila < filas) {
            if (!matriz[nuevaCol][nuevaFila].esObstaculo) {
                jugador = matriz[nuevaCol][nuevaFila];
            }
        }
    }
    
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
    
    // Renderizado de la Interfaz Gráfica (Vista)
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Dibujar cuadricula (nodos) y obstáculos (aristas bloqueadas)
        for (int i = 0; i < columnas; i++) {
            for (int j = 0; j < filas; j++) {
                if (matriz[i][j].esObstaculo) {
                    g.setColor(new Color(100, 100, 100)); // Gris para obstáculos
                    g.fillRect(i * tamanoCelda, j * tamanoCelda, tamanoCelda, tamanoCelda);
                } else {
                    g.setColor(new Color(40, 40, 40)); // Gris oscuro para el fondo
                    g.drawRect(i * tamanoCelda, j * tamanoCelda, tamanoCelda, tamanoCelda);
                }
            }
        }
        
        // Dibujar el camino trazado por A*
        g.setColor(new Color(255, 255, 0, 80)); // Amarillo semi-transparente
        for (Nodo n : rutaEncontrada) {
            g.fillRect(n.col * tamanoCelda + 10, n.fila * tamanoCelda + 10, tamanoCelda - 20, tamanoCelda - 20);
        }
        
        // Dibujar jugador (Azul)
        g.setColor(new Color(50, 150, 255));
        g.fillOval(jugador.col * tamanoCelda + 5, jugador.fila * tamanoCelda + 5, tamanoCelda - 10, tamanoCelda - 10);
        
        // Dibujar enemigo (Rojo)
        g.setColor(new Color(255, 50, 50));
        g.fillOval(enemigo.col * tamanoCelda + 5, enemigo.fila * tamanoCelda + 5, tamanoCelda - 10, tamanoCelda - 10);
    }
}