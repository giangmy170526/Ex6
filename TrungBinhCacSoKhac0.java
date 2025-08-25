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
public class TrungBinhCacSoKhac0 {
    public static void main(String[] args) {
         Scanner sc = new Scanner (System.in);
         long sum = 0;
         int dem = 0;
         while (true){
             int n = sc.nextInt();
             if (n != 0){
                 dem++;
                 sum += n;
             }
             else{
                 break;
             }
         }
        if (dem == 0 || dem == 1){
            System.out.println("Khong du dieu kien");
        }
        else {
            System.out.println("Gia tri trung binh: " + 1.0*sum/dem);
        }
    }
}
