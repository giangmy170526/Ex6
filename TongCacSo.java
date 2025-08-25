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
public class TongCacSo {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        long sum = 0;
        for (int i=1 ; i <= n ; i++){
            sum += i;
        }
        System.out.println(sum);
    }
}
