/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ALDA
 */
public class LatihanKapasitas {
    public static void main(String[] args) {
        long angkaBesar = 3000000000L; 
        int angkaKecil = (int) angkaBesar; 
        
        System.out.println("Nilai awal (long): " + angkaBesar);
        System.out.println("Nilai setelah casting ke int: " + angkaKecil);
       
        if (angkaBesar != (long) angkaKecil) {
            System.out.println("Kesimpulan: Terjadi Truncation (Data Hilang)!"); [cite: 46]
        } else {
            System.out.println("Kesimpulan: Data aman.");
        }
    }
}
