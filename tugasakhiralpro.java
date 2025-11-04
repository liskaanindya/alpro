import java.util.Scanner;

public class tugasakhiralpro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 

        // Meminta input nama pembeli
        System.out.print("Masukkan nama pembeli: ");
        String namaPembeli = input.nextLine();
        System.out.print("Masukkan section: ");
        String section = input.nextLine();
        System.out.print("Masukkan jumlah tiket yang dibeli: ");
        int jumlahTiketYangdibeli=input.nextInt();

        int totalHarga = 0;
        int pajak = 0;

        switch (section) {
            case "vip":
            totalHarga = 750000 *jumlahTiketYangdibeli;
            pajak = totalHarga *10/100;
            totalHarga = totalHarga + pajak;
                System.out.println("vip");
                break;
            case "gold":
            totalHarga = 500000 *jumlahTiketYangdibeli;
            pajak = totalHarga *10/100;
            totalHarga = totalHarga + pajak;
                System.out.println("gold");
                break;
            case "silver":
            totalHarga = 300000 *jumlahTiketYangdibeli;
            pajak = totalHarga *10/100;
            totalHarga = totalHarga + pajak;
                System.out.println("silver");
                break;
            case "bronze":
            totalHarga = 150000 *jumlahTiketYangdibeli;
            pajak = totalHarga *10/100;
            totalHarga = totalHarga + pajak;
                System.out.println("bronze");
                break;
            default:
                System.out.println("section tempat duduk");
        }

        System.out.println("Harga tiket untuk " + namaPembeli + " di section " + section + "adalah : " + totalHarga);
    }
    
}
