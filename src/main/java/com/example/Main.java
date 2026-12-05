package com.example;
/*
* File: Main.java
* Author: Pál Orsolya
* Copyright: 2026, Pál Orsolya
* Group: II-E
* Date: 2026-11-29
* Github: https://github.com/orsolyapal/gula
* Licenc: MIT
*/

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("A program egy négyzet alapú gúla térfogatának kiszámítását végzi.");
        Scanner scanner = new Scanner(System.in);  

        double baseSide = getValidInput(scanner, "Adja meg a gúla alapélének hosszát: ");        
        double height = getValidInput(scanner, "Adja meg a magasságot: ");
        scanner.close();

        double volume = calculateVolume(baseSide, height);
        System.out.println("A gúla térfogata: " + volume);
        
    }

    private static double getValidInput(Scanner scanner, String prompt) {
        String inputStr;
        double value = 0;
        boolean validInput = false;
        do {
            System.out.print(prompt);
            inputStr = scanner.nextLine();
            inputStr = inputStr.replace(',', '.');
            if (!isValidInput(inputStr)) {
                validInput = false;
                System.out.println("Hibás input! Kérem, adjon meg egy pozitív számot.");
            } else {
                value = Double.parseDouble(inputStr);
                validInput = true;
            }
        } while (!validInput);
        return value;
    }

    private static boolean isValidInput(String input) {
        double value;
        try {
            value = Double.parseDouble(input);
            return value >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static double calculateVolume(double baseSide, double height) {
        return (Math.pow(baseSide, 2) * height) / 3.0;
    }   
}