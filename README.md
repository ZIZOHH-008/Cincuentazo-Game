### Later
- Implementar por lo menos 3 Clases de pruebas unitarias (unitarias, de integración, funcionales)

- Efectos en los bordes al pararme en las cartas y la baraja (notar al usuario está parado en algo (UI y UX))
- Implementar dos hilos

- Javadoc



<br>
<br>




### Posibles preguntas
_Probablemente_
- As sume 11 cuando pueda, en lugar de 10
- cambiar las cartas que restan y las que suman (cambiar valores, específicamente a una carta, o en general)
- Que sumen lo que vale la carta
- Que una carta en específico sume o reste de más
- El jugador humano empiece de segundo, tercero, que no sea rotativo, que sea en contra de las manecillas
- El jugador humano sea automático como una máquina
- Pasar la excepción a otro tipo


_Fácil, no creo_
- El máximo ya no sea 50, sino otro valor
- Tener más decks
- Hayan más de cierto tipo de carta
- Siempre salgan las mismas cartas


_No creo_
- Que los bots no muestren el reverso, sino la carta que tienen
- Son 4 cartas, puede pedir que sean más o menos
- Una casilla de carta injugable




## _Developers_
- Brian Rodríguez - 2420014
- Juan Manuel Parra - 2538414
- Nicolas Martinez Mendez - 2541072


## Ubicación Excepciones
- All 3 controllers have an IOException (checked exception) because it inherits from Exception
- All 3 controller views have a checked exception
- The exitGame method in GameView also has a checked exception
- In CardImage, the getCardImage method has 2 unchecked exceptions
- In Game, the playCard method has 1 unchecked exception
- DeckException is a custom exception created for Deck, specifically in the dealCard() method