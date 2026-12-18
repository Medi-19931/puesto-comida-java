# Bocado Express

Videojuego de consola en Java (versión **1.2**) desarrollado para la asignatura de **Programación (1º DAW)**. El juego simula un puesto de comida rápida donde el jugador atiende pedidos de clientes con arte ASCII en terminal.

## Descripción y jugabilidad

En esta versión el núcleo jugable es el **Día 1 (Hot Dog)**, compuesto por **6 turnos** (`PEDIDOS_TOTALES = 6`). En cada turno:

* Se genera un pedido aleatorio del cliente: cantidad de hot dogs (0–3), combinación de salsas (`Kétchup y Mostaza`, `Kétchup`, `Mostaza`, `Sin salsa`) y cantidad de sodas (0–3)
* Se muestra la pantalla en consola con el menú de precios (`HOTDOG 1.50€`, `SODA 50€`) y el pedido del cliente
* El jugador introduce cuántas unidades prepara y, si hay hot dogs, responde `si` o `no` para kétchup y mostaza
* El programa compara la estructura del pedido armado por el jugador con la del cliente (`Arrays.deepEquals` y `Arrays.equals`) y suma puntos en el contador del nivel
* Si el jugador no pide hot dogs ni sodas en el turno, se aplica la regla actual de turno sin pedido y suma el punto
* Al completar **6/6** en el Día 1 se desbloquea el **Día 2** (que por ahora queda en *"En proceso creativo"*; los días 3 y 4 y la categoría *Patatas Fritas* figuran como pendientes/próximamente)

## Cómo jugar

1. Ejecuta el programa y elige `1` (**Niveles**) en el menú principal (`2` para salir).
2. Selecciona `1` (**DÍA 1**)[cite: 11, 13].
3. Observa el pedido en pantalla e introduce:
   * Cantidad de hot dogs (`0` a `3`)[cite: 11, 13]
   * Por cada hot dog, `si` o `no` en kétchup y en mostaza[cite: 11, 13]
   * Cantidad de sodas (`0` a `3`)[cite: 11, 13]
4. Revisa si el turno fue `CORRECTO` o `INCORRECTO` y el marcador `X / 6`[cite: 11, 13].
5. Al volver a **Niveles**, verás tu puntuación guardada y el estado de desbloqueo[cite: 11, 13].

## Estructura del proyecto

```text
.
├── src/
│   └── BocadoExpress.java   # O Juego.java según tu carpeta de entrega
├── .gitignore
└── README.md
