import java.util.Scanner;
public class tugasakhir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Meminta input alas tinggi dari pengguna
        System.out.print("Masukkan nilai alas: ");
        double alas = input.nextDouble();
        System.out.print("Masukkan nilai tinggi: ");
        double tinggi = input.nextDouble();

        // Melakukan operasi luas segitiga
        double hasil = 0.5 * alas * tinggi;
        System.out.print("Masukkan hasil luas segitiga: " + hasil);

    }
    
}
