package org.example.CincuentazoGame.Threads;

import javafx.application.Platform;

import java.util.function.IntConsumer;

/**
 * Thread that counts the seconds of a game.
 * Every second it reports the elapsed time on the JavaFX thread,
 * so the UI is only updated from one thread.
 */
public class GameTimerThread extends Thread {

    private final IntConsumer onTick;
    private volatile boolean running = true;
    private int seconds = 0;

    public GameTimerThread(IntConsumer onTick) {
        this.onTick = onTick;
        setName("game-timer-thread");
        setDaemon(true); // does not keep the app alive after closing the window
    }

    @Override
    public void run() {
        System.out.println("[LOG]: " + getName() + " started");
        while (running) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return; // cancelled while sleeping
            }

            if (!running) {
                return;
            }

            seconds++;
            final int elapsed = seconds;
            Platform.runLater(() -> onTick.accept(elapsed));
        }
    }

    /** Stops the timer. */
    public void cancel() {
        running = false;
        interrupt();
    }
}