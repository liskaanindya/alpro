import java.util.Scanner;
public class nestedloop {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
          System.out.print("Masukkan Nama Turnamen: ");
          String namaTurnamen = input.nextLine();
          System.out.print("Masukkan jumlah tim: ");
          int jumlahTim = input.nextInt();
          input.nextLine();

          // Outer loop
          for(int i = 1; i <= jumlahTim; i++)
          {
        System.out.println("Tim ke-"+i );
        System.out.print("Masukkan Nama tim: ");
        String namaTim = input.nextLine();
        System.out.print("Masukkan Jumlah pertandingan: ");
        int jumlahPertandingan = input.nextInt();
        input.nextLine();
        int TotalSkor = 0;
        // Inner loop
        for(int j = 1; j <= jumlahPertandingan; j++) {
        System.out.println("Masukkan skor yg di peroleh: ");
        int skor = input.nextInt();
            input.nextLine();
            TotalSkor+=skor;
        }
        System.out.println(" ");

    }
    }
    
}
