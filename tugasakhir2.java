import java.util.Scanner;

public class tugasakhir2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Meminta input nilai luas dari pengguna
        System.out.print("Masukkan nilai jarijari: ");
        double jarijari = input.nextDouble();

        double phi = 3.14;

        // Melakukan operasi luas lingkaran
        double lingkaran = phi * jarijari * jarijari;
        System.out.print("Masukkan hasil luas lingkaran: " + lingkaran); 2

    }
    
}
