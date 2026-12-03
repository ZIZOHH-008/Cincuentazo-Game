## _Developers_
- Brian Rodríguez - 2420014
- Juan Manuel Parra - 2538414
- Nicolas Martinez Mendez - 2541072


## Exceptions locations
- All 3 controllers have an IOException (checked exception) because it inherits from Exception
- All 3 controller views have a checked exception
- The exitGame method in GameView also has a checked exception
- In CardImage, the getCardImage method has 2 unchecked exceptions
- In Game, the playCard method has 1 unchecked exception
- DeckException is a custom exception created for Deck, specifically in the dealCard() method