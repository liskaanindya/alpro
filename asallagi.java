import java.util.Scanner;

public class asallagi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int TARIF_NORMAL = 10000;      
        final int TARIF_LEBIH = 15000;       
        final int BATAS_JAM_NORMAL = 16;     


        double totalJamLembur;
        long totalHonorLembur = 0; 

        System.out.println("--- PROGRAM PERHITUNGAN HONOR LEMBUR PT. MURAH HATI ---");
        
        
        System.out.print("Masukkan Total Jam Lembur: ");
        if (scanner.hasNextDouble()) {
            totalJamLembur = scanner.nextDouble();
        } else {
            System.out.println("Input tidak valid. Harap masukkan nilai numerik.");
            scanner.close();
            
        }

        /
        if (totalJamLembur <= 0) {
            // Jika jam lembur 0 atau negatif
            totalHonorLembur = 0;
            
        } else if (totalJamLembur <= BATAS_JAM_NORMAL) {
            // Kasus 1: Lembur <= 16 jam (Tarif Rp 10.000/jam)
            totalHonorLembur = (long) (totalJamLembur * TARIF_NORMAL);
            
        } else {
            // Kasus 2: Lembur > 16 jam (Tarif Rp 10.000 untuk 16 jam pertama, dan Rp 15.000 untuk sisanya)
            
            // a. Hitung honor untuk 16 jam pertama
            long honor16JamPertama = (long) (BATAS_JAM_NORMAL * TARIF_NORMAL);
            
            // b. Hitung sisa jam lembur
            double sisaJamLembur = totalJamLembur - BATAS_JAM_NORMAL;
            
            // c. Hitung honor untuk sisa jam lembur
            long honorSisa = (long) (sisaJamLembur * TARIF_LEBIH);
            
            // d. Hitung total honor
            totalHonorLembur = honor16JamPertama + honorSisa;
        }

        // Output hasil perhitungan
        System.out.println("\n--- Output Program ---");
        // Gunakan format yang konsisten, bisa disederhanakan seperti contoh
        // System.out.printf("Total Jam Lembur: %.1f\tHonor Lembur = %,d\n", totalJamLembur, totalHonorLembur);
        
        // Output berdasarkan format yang diminta di soal (Contoh Output Program)
        System.out.printf("Total jam lembur: %.1f\tTotal Honor Lembur = %,d.0\n", totalJamLembur, totalHonorLembur);


        // Tutup scanner
        scanner.close();
    }
} 
    
