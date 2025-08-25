/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6;

import java.util.Scanner;

/**
 *
 * @author ACER
 */
public class DoWhile {
        public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        do {
            System.out.print("Nhap lai: ");
            n = sc.nextInt();
        }while (n < 1 || n > 10);
        System.out.println("Nhap ok: " + n);
    }
}
