## Por el momento
0. GameController tiene métodos que deberían estar en GameView
1. Boton de salir 
2. Boton ayuda: Game y Welcome (Ventana de advertencia con instrucciones)
3. Informar cartas en el Deck en el repectivo field 
4. HU-3 - Validar lo de poner carta válida sin exceder 50 (alertbox maybe)
5. HU-3 + HU-5



### Futuro
- Color WelcomeView
- Efectos en los bordes al pararme
  - Arreglar lo del Style.css (no lo reconoce)

- Se está poniendo lento... PONER HILOS
- Pasar todos los métodos a publicos como en POO


<br>


### HU-3 Jugar carta
- ~~La carta jugada se coloca encima de la carta anterior en la mesa.~~
- ~~La carta seleccionada se mueve de la mano del jugador a la mesa.~~
- ~~Se actualiza la carta visible en la mesa.~~
- ~~El jugador humano puede seleccionar una carta que cumple con la regla de no exceder el 50 la suma de la mesa.
- ~~El jugador maquina puede seleccionar una carta en un tiempo entre 2 a 4 segundos que cumple con la regla de no exceder el 50 la suma de la mesa.



<br>


### HU-5 Eliminación jugador
- Un jugador es eliminado cuando en su mano no tenga una carta para jugar.
- Las cartas del jugador eliminado son enviadas al mazo y quedan disponibles para ser tomadas por un jugador.


<br>


### HU-6 Final
- Se finalizará el juego cuando solo queda un jugador en juego.
- Declara ganador al único jugador en juego.


<br>



### Transversales
- Excepciones marcadas, no marcadas y propias (usar finally, cerrar conexiones)
    - Advertencia de que ya no hay más cartas en el mazo - Posible caso de uso
- Implementar dos hilos
- Mínimo un patrón de diseño (**Singlenton, Facade** --- Strategy, Adapter, Builder)

- Interfaz intuitiva con aspectos básicos de UX y UI.
- MVC
- Javadoc






<br>
<br>
<br>


### HU-1 Inicio
- ~~El jugador humano podrá seleccionar si desea jugar con 1, 2 o 3 jugadores máquina.~~
- ~~El jugador humano podrá iniciar el juego.~~


### HU-2 - Preparación
- ~~El mazo restante está disponible para que los jugadores tomen cartas - Crear mazo~~
- ~~El jugador humano y los jugadores máquina reciben 4 cartas cada uno - Repartir cartas~~
- ~~Una carta se coloca boca arriba en la mesa como carta inicial - Carta inicial~~
- ~~El juego muestra la mano inicial de cada jugador y la carta en la mesa.~~
- ~~El resto de las cartas quedan en el mazo boca abajo.~~
- ~~Las cartas del jugador humano se muestran boca arriba.~~
- ~~Las cartas de los jugadores maquina se muestran boca abajo.~~


### HU-4 Tomar carta del mazo
- ~~El jugador humano puede tomar una carta del mazo después de jugar una en la mesa.~~
- ~~El jugador maquina puede tomar una carta del mazo en un tiempo entre 2 a 4 segundos después de jugar una en la mesa.~~
- ~~La carta tomada se agrega a la mano del jugador.~~
- ~~La mano del jugador se actualiza con la nueva carta.~~
- ~~El turno pasa al siguiente jugador.~~





<br>
<br>


### Posibles preguntas
- Más decks
- Hallan más de cierto tipo de cartas
- Siempre salgan las mismas cartas
- cambiar las cartas que restan y las que suman (cambiar valores, específicamente a una carta, o en general)
  - Que sumen lo que vale la carta
- Que una carta en específico sume o reste de más
- Que no muestren el reverso, sino la carta que tienen
- Son 4 cartas, puede pedir que sean más o menos
- Una casilla de carta injugable
- El jugador humano empiece de segundo, tercero, etc.
- El jugador humano sea automático como una máquina
- El máximo ya no sea 50, sino otro valor


## _Developers_
- Brian Rodríguez - 2420014
- Juan Manuel Parra - 2538414
- Nicolas Martinez Mendez - 2541072
