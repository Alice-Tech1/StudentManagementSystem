package main;
import forms.HomePage;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            new HomePage().setVisible(true);
        });

    }
}