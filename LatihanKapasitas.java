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
        // Angka ini melebihi kapasitas maksimal tipe data 'int'
        long angkaBesar = 3000000000L; 
        
        // Melakukan EXPLICIT CASTING (TipeTarget) Nilai [cite: 24, 25]
        // Memaksa long (64 bit) masuk ke int (32 bit) [cite: 42]
        int angkaKecil = (int) angkaBesar; 
        
        System.out.println("Nilai awal (long): " + angkaBesar);
        
        // Hasilnya akan berubah drastis karena pemotongan bit [cite: 43]
        System.out.println("Nilai setelah casting ke int: " + angkaKecil);
       
        if (angkaBesar != (long) angkaKecil) {
            System.out.println("Kesimpulan: Terjadi Truncation (Data Hilang)!"); [cite: 46]
        } else {
            System.out.println("Kesimpulan: Data aman.");
        }
    }
}
