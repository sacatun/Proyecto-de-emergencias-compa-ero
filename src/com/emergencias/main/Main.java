package com.emergencias.main;

import com.emergencias.controller.EmergencyManager;

public class Main {

    private static final int UMBRAL_ACTIVACION = 50;

    public static void main(String[] args) {

        EmergencyManager manager = new EmergencyManager(UMBRAL_ACTIVACION);

        manager.startSystem();
    }
}