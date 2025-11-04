import java.util.Scanner;
public class praktikumakhir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama = ");
        String nama = input.nextLine();
        System.out.print("Masukkan jumlah hari = ");
        int jumlahHari = input.nextInt(); 

        int TotalBelajar =0;
        for (int i = 1; i <= jumlahHari; i++){
            System.out.print("Masukkan jam belajar hari ke 1 = ");
            int jumlahJam = input.nextInt();
        if (jumlahJam >= 2 ) {
            System.out.println("Target belajar hari ke-" + i+ " Tercapai");

        } else{
            System.out.println("Target belajar kamu hari ke-" + i+ " Belum tercapai");
        }
        TotalBelajar += jumlahJam;
        } 
        System.out.println("Total jumlah Jam: "+ TotalBelajar);


        }
        


    }
    

