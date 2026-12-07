# Damas con JavaFX

Hecho por Kiome Garcia Samboy

Este es mi proyecto individual del curso: un juego de damas para dos jugadores, hecho en Java con JavaFX. Los dos juegan en la misma computadora y se van turnando. No usé ninguna librería externa, solo JavaFX y el JDK.


## Cómo ejecutarlo en Visual Studio Code

1. Descomprime el proyecto y, en VS Code, ve a *Archivo → Abrir carpeta* y elige la carpeta `damas-javafx` (la que tiene adentro `src`). Es importante abrir esa y no la carpeta de afuera.

2. Dentro del proyecto crea una carpeta que se llame `.vscode` y, adentro, un archivo `settings.json` con esto:

   ```json
   {
     "java.project.sourcePaths": ["src"],
     "java.project.referencedLibraries": ["C:/javafx-sdk-21/lib/*.jar"]
   }
   ```

3. En esa misma carpeta crea otro archivo, `launch.json`:

   ```json
   {
     "version": "0.2.0",
     "configurations": [
       {
         "type": "java",
         "name": "Damas",
         "request": "launch",
         "mainClass": "damas.Main",
         "vmArgs": "--module-path C:/javafx-sdk-21/lib --add-modules javafx.controls,javafx.media"
       }
     ]
   }
   ```

   En los dos archivos hay que cambiar `C:/javafx-sdk-21/lib` por la ruta donde tengas tu JavaFX.

4. Abre `src/damas/Main.java` y presiona `F5` (o *Ejecutar → Iniciar depuración*). Si todo está bien se abre la ventana con el menú principal.

Si sale el error "JavaFX runtime components are missing", casi siempre es que la ruta del `vmArgs` está mal escrita. Si los `import javafx` salen en rojo, hay que revisar la ruta de `settings.json` y cerrar y volver a abrir VS Code.

## Cómo se juega

Todo se maneja con el mouse.

- Menú principal: se escriben los nombres de los dos jugadores y se elige entre Nueva partida, Cargar partida*, Historial de partidas o Salir.
- Mover una pieza: haz clic en una de tus fichas. Se marcan las casillas a las que puede ir: los puntos verdes son movimientos normales y los puntos naranja son capturas. Después haz clic en la casilla donde la quieres poner. Si cambias de idea, haz clic en otra de tus fichas.
- Turnos: empiezan las blancas. Arriba del tablero se ve de quién es el turno, cuántas capturas lleva cada jugador y cuántas piezas le quedan.
- Guardar partida: el botón Guardar partida (abajo del tablero) la guarda para seguirla después con Cargar partida desde el menú. Solo hay una partida guardada a la vez, si guardas otra reemplaza la anterior.
- Volver al menú: el botón de abajo te saca de la partida sin guardarla.
- Pantalla de fin: cuando alguien gana sale el nombre del ganador y se puede Jugar de nuevo o Volver al menú.

## Reglas que implementé

- Tablero de 8×8 con casillas alternadas y 12 piezas por jugador.
- Las piezas se mueven en diagonal y solo hacia adelante.
- Si hay una captura disponible, es obligatoria. Si después de capturar la misma pieza puede seguir capturando, el turno continúa con esa pieza (captura múltiple).
- Cuando un peón llega a la última fila se corona y se vuelve dama. La dama se marca con una D y se mueve y captura en las dos direcciones.
- La partida termina cuando a un jugador no le quedan piezas o no se puede mover. Gana el otro.
- Si se intenta un movimiento que no se puede, el juego avisa con un mensaje y sigue normal.

## Archivos que genera el juego

Estos archivos aparecen solos en la carpeta del proyecto cuando se usan:

- `partida_guardada.dat`: la partida guardada. Está hecha con serialización, por eso es binario y no se puede abrir como texto.
- `historial.csv`: una línea por cada partida terminada, con la fecha, el ganador y la cantidad de movimientos (turnos). Una captura múltiple cuenta como un solo movimiento.

Si un archivo no existe o está dañado, el programa muestra un aviso y sigue funcionando, no se cierra.

## Música

El juego busca tres canciones en la carpeta `recursos`: `menu.mp3`, `juego.mp3` y `victoria.mp3`. La del menú y la del tablero se repiten, y la de victoria suena una sola vez. Si falta alguna, el juego funciona igual pero sin sonido. Por eso en el `launch.json` también se agrega el módulo `javafx.media`.

## Cómo está organizado el código

Separé la lógica del juego de la interfaz. El paquete `modelo` no usa nada de JavaFX, solo tiene las reglas, y las pantallas solo dibujan lo que la partida les dice.

- `damas.modelo`: `Equipo`, `Pieza` (clase abstracta), `Peon`, `Dama`, `Casilla`, `Tablero`, `Movimiento`, `Jugador` y `Partida`. `Peon` y `Dama` heredan de `Pieza` y cada una define sus propias direcciones de movimiento; `Partida` las trata a todas como `Pieza`.
- `damas.excepciones`: `MovimientoInvalidoException` y `ArchivoPartidaException`, que son las dos excepciones propias.
- `damas.persistencia`: `GestorArchivos` (guardar y cargar con serialización, y el historial en CSV) y `RegistroPartida`.
- `damas.ui`: `MainApp`, `VistaMenu`, `VistaJuego`, `VistaFin`, `VistaHistorial` y `GestorMusica`.
- `damas.Main`: es el que arranca el programa.

Para los elementos del juego usé colecciones: `ArrayList` para las piezas, los movimientos y el historial, y un `EnumMap` para los jugadores.
