package org.example.CincuentazoGame.Models;


/**
 * Defines the operations for displaying information dialogs and game instructions.
 */
public interface IAlertBox {

    /**
     * Displays an information dialog with a title, header, and message.
     *
     * @param title the title of the dialog window.
     * @param header the header text displayed in the dialog.
     * @param message the information displayed in the dialog.
     */
    void showInformationBox(String title, String header, String message);

    /**
     * Displays the instructions for playing Cincuentazo.
     */
    void showInstructions();
}