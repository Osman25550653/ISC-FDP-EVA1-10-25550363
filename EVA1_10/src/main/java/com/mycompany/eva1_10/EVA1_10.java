/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_10;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_10 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double far, cent;
        System.out.println("Temperatura en grados Farenhe:");
        far = input.nextDouble();
        cent = 5 * (far - 32) / 9;
        System.out.println("La temperatura es cent es:");
        System.out.println(cent);
        
    }
}
