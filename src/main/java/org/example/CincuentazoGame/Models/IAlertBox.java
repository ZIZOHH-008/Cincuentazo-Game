package org.example.CincuentazoGame.Models;


public interface IAlertBox {

    boolean showConfirmBox(String title, String header, String message);


    void showInformationBox(String title, String header, String message);
}