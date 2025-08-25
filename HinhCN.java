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
public class HinhCN {
    public static void main(String[] args) {
       Scanner sc = new Scanner (System.in);
        int h = sc.nextInt() , w = sc.nextInt();
        for (int i=1 ; i <= h ; i++){
            for (int j=1; j <= w ; j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
