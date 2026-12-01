package org.example.CincuentazoGame.Models;


public interface IAlertBox {

    //For the Exit button, later, maybe tomorrow
    boolean showConfirmBox(String title, String header, String message);


    void showInformationBox(String title, String header, String message);
}