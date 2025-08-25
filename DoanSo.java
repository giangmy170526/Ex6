/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author ACER
 */
public class DoanSo {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Random rand = new Random();
        int roll = rand.nextInt(100) + 1;
        while (true){
            int n = sc.nextInt();
            if (n > roll) {
                System.out.println(n + " dang co gia tri lon hon gia tri can doan");
            }
            else if (n < roll){
                System.out.println(n + " dang co gia tri nho hon gia tri can doan");
            }
            else {
                System.out.println("Chuc mung ban da doan dung");
                break;
            }
        }
    }
}
