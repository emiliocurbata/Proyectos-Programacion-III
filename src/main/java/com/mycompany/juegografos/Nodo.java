package com.mycompany.juegografos;

/**
 * Proyecto: Pathfinding A* - Teoría de Grafos
 * Autor: Emilio Curbata
 * Asignatura: Técnicas de Programación 3
 */

public class Nodo {
    public int col, fila;
    public int costoG, costoH, costoF;
    public Nodo padre;
    public boolean esObstaculo;
    
    public Nodo(int col, int fila) {
        this.col = col;
        this.fila = fila;
        this.esObstaculo = false;
    }
}