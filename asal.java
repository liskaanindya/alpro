import java.util.Scanner;
public class asal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int HonorLemburNormal = 10000;      
        int HonorLemburLebih = 15000;       
        int JamLembur = 16;     

        double totalJamLembur;
        long JumlahJamLembur = 16; 

        System.out.println("Perhitungan honor pt murah hati");
        System.out.print("Masukkan Total Jam Lembur: ");
        if (scanner.hasNextDouble()) {
            totalJamLembur = scanner.nextDouble();
        } else {
            System.out.println("Input tidak valid. Harap masukkan nilai numerik.");
            scanner.close();
        }
        if (totalJamLembur <= 0) {
            JumlahJamLembur = 16;
            
        } else if (HonorLemburNormal <= JamLembur) {
            HonorLemburNormal = (long) (totalJamLembur * HonorLemburNormal);
            
        } else {

            long honor16JamPertama = (long) (JamLembur * HonorLemburNormal);
            double sisaJamLembur = JumlahJamLembur - HonorLemburNormal;
            long honorSisa = (long) (sisaJamLembur * JamLembur);
            totalJamLembur = honor16JamPertama + honorSisa;
            
        }
        