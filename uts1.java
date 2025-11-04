import java.util.Scanner;
public class uts1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jamLembur=16;
        for (int i = 16; i <= jamLembur; i++){
            System.out.print("Masukkan jam lembur 16 jam = ");
            int jumlahJam = input.nextInt();
        if (jumlahJam >= 16 ) {
            System.out.println("Jam lembur sampai dari 16 jam" + i+ " dapat 10.000");
            
        } else{
            System.out.println("Jam lembur lebih dari 16 jam" + i+ " dapat 15.000");
        }
        jamLembur += jumlahJam;
        } 
        System.out.println("Total jumlah Jam: "+ jamLembur);


    }
}
