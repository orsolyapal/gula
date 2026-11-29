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
        System.out.println("Egy négyzet alapú gúla térfogatának kiszámításához adja meg az alapél hosszát és a magasságot.");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Adja meg az alapél hosszát: ");
        String baseSideStr = scanner.nextLine();
        baseSideStr = baseSideStr.replace(',', '.');
        double baseSide = Double.parseDouble(baseSideStr);
        System.out.print("Adja meg a magasságot: ");
        String heightStr = scanner.nextLine();
        heightStr = heightStr.replace(',', '.');
        double height = Double.parseDouble(heightStr);
        double volume = (Math.pow(baseSide, 2) * height) / 3.0;
        System.out.println("A gúla térfogata: " + volume);
        scanner.close();
    }
}