import java.util.Scanner;

public class iyah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Masukkan nama turnamen: ");
        String namaTurnamen = input.nextLine();

        System.out.print("Masukkan jumlah tim peserta: ");
        int jumlahTim = input.nextInt();
        input.nextLine(); 

        String namaPemenang = "";
        int skorTertinggi = 0;

        System.out.println("=== REKAP " + namaTurnamen.toUpperCase() + " ===");

        
        for (int i = 1; i <= jumlahTim; i++) {
            System.out.println("Tim ke-" + i);
            System.out.print("Masukkan nama tim: ");
            String namaTim = input.nextLine();

            System.out.print("Masukkan jumlah pertandingan: ");
            int jumlahPertandingan = input.nextInt();

            int totalSkor = 0;

            
            for (int j = 1; j <= jumlahPertandingan; j++) {
                System.out.print("Masukkan skor pertandingan ke-" + j + ": ");
                int skor = input.nextInt();
                totalSkor += skor;
            }
            input.nextLine(); 

            System.out.println("Total skor tim =" + namaTim + ": " + totalSkor);

           
            if (totalSkor > skorTertinggi) {
                skorTertinggi = totalSkor;
                namaPemenang = namaTim;
            }
            System.out.println("peraihan:"+ namaTim +" (skor: " + totalSkor +")");
            System.out.println("peraihan:"+ namaTim +" (skor: " + totalSkor +")");
        }

        
        System.out.println("=== HASIL AKHIR TURNAMEN ===");
        System.out.println("Pemenang: " + namaPemenang + " (Skor: " + skorTertinggi + ")");


    }
}
    

