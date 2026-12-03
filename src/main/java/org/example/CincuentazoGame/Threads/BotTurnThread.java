package org.example.CincuentazoGame.Threads;

import javafx.application.Platform;

/**
 * Thread that simulates the "thinking time" of a bot.
 * It sleeps for the given delay and then runs the action on the JavaFX thread,
 * so the game model and the UI are only touched from one thread.
 */
public class BotTurnThread extends Thread {

    private final int delayMillis;
    private final Runnable action;
    private volatile boolean cancelled = false;

    public BotTurnThread(int delayMillis, Runnable action) {
        this.delayMillis = delayMillis;
        this.action = action;
        setName("bot-turn-thread");
        setDaemon(true); // does not keep the app alive after closing the window
    }

    @Override
    public void run() {
        System.out.println("[LOG]: " + getName() + " waiting " + delayMillis + " ms");
        try {
            Thread.sleep(delayMillis);
            if (!cancelled) {
                Platform.runLater(action);
            }
        } catch (InterruptedException e) {
            // Cancelled while sleeping: just finish the thread
        }
    }

    /** Stops the bot turn if it has not run yet. */
    public void cancel() {
        cancelled = true;
        interrupt();
    }
}