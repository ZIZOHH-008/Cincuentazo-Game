### HU-5 Eliminación jugador
- Un jugador es eliminado cuando en su mano no tenga una carta para jugar.
  -  Actualmente, si el bot no tiene que jugar, el juego se queda ahí infinitamente
- Las cartas del jugador eliminado son enviadas al mazo y quedan disponibles para ser tomadas por un jugador.


### HU-6 Final
- Se finalizará el juego cuando solo queda un jugador en juego.
- Declara ganador al único jugador en juego.


<br>


### Later
- Boton ayuda: Game y Welcome (Ventana de advertencia con instrucciones) - IAlertBox?
- Color WelcomeView
- Arreglar lo del Style.css (no lo reconoce)
- Efectos en los bordes al pararme en las cartas y la baraja
- Que se note que el usuario está parado en algo (UI y UX)


- Los bots siempre tienen cartas útiles? (que los hgan mermar cuando esté sobre el 50)

- Excepciones marcadas, no marcadas y propias (usar finally, cerrar conexiones)
  - Advertencia de que ya no hay más cartas en el mazo - Posible caso de uso
- Implementar dos hilos
- Mínimo un patrón de diseño (**Singlenton, Facade** --- Strategy, Adapter, Builder)

- Javadoc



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