/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.LatihanKelulusan to edit this template
 */
package LatihanKelulusan;

/**
 *
 * @author ALDA
 */
// Pastikan ada import di paling atas file
import java.util.Scanner; 

public class LatihanKelulusan {
    public static void main(String[] args) { // Harus persis seperti ini
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai: ");
        double nilai = input.nextDouble();
        
        int hasil = (int) nilai; // Casting sesuai Modul 3 [cite: 25]
        
        if (hasil >= 75) {
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }
    }
}