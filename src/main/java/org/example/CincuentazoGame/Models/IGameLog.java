package org.example.CincuentazoGame.Models;


/**
 * Defines a default method for logging game events to the console.
 */
public interface IGameLog {

    /**
     * Prints a game event message to the console.
     *
     * @param mensaje the message describing the event to be logged.
     */
    default void logEvent(String mensaje) {
        System.out.println("[LOG]: " + mensaje);
    }
}