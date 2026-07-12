# Proyecto de Grafos: Pathfinding A* (2D)

Este es el código fuente del proyecto práctico para la asignatura Técnicas de Programación 3.

El programa es una simulación gráfica en 2D donde una IA (enemigo) persigue al jugador utilizando el algoritmo de búsqueda A* (A-estrella). El sistema conceptualiza la cuadrícula como un grafo y recalcula la ruta óptima en tiempo real para esquivar tanto los obstáculos estáticos como los móviles.

## Requisitos previos
* Tener instalado Java (JDK 8 o superior).
* Apache NetBeans IDE (recomendado para mantener la estructura del proyecto).
* Git instalado en tu computadora.

## Cómo instalar y ejecutar el proyecto

### Opción 1: Usando NetBeans (Recomendado)
1. Abre tu terminal o consola y clona este repositorio con el siguiente comando:
   `git clone https://github.com/emiliocurbata/Proyectos-Programacion-III.git`
2. Abre NetBeans y ve al menú `File > Open Project`.
3. Busca la carpeta `Proyectos-Programacion-III` que se acaba de descargar y ábrela.
4. En el panel de la izquierda, despliega los paquetes hasta llegar a `juegografos`.
5. Haz clic derecho sobre el archivo `JuegoGrafos.java` y selecciona `Run File` (o presiona Shift + F6).

### Opción 2: Desde la consola de comandos
1. Clona el repositorio:
   `git clone https://github.com/emiliocurbata/Proyectos-Programacion-III.git`
2. Navega hasta la carpeta donde están los archivos `.java`:
   `cd Proyectos-Programacion-III/src/juegografos`
3. Compila todos los archivos:
   `javac *.java`
4. Retrocede a la carpeta `src`:
   `cd ..`
5. Ejecuta la clase principal:
   `java juegografos.JuegoGrafos`

## Controles e Interacción
* **Jugador (Círculo Azul):** Se mueve utilizando las flechas de dirección del teclado (Arriba, Abajo, Izquierda, Derecha).
* **Enemigo (Círculo Rojo):** Se mueve solo, persiguiendo al jugador basándose en el cálculo del algoritmo.
* **Ruta (Sombreado Amarillo):** Muestra visualmente las celdas que el algoritmo ha seleccionado como el camino más corto.

---
**Desarrollado por:** Emilio Curbata
Universidad Nacional Experimental de Guayana (UNEG)
