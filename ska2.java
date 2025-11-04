import java.util.Scanner;
public class ska2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angka1,angka2,total;

        System.out.print("Masukkan angka pertama:");
        angka1 = sc.nextInt();
        System.out.print("Masukkan angka kedua:");
        angka2 = sc.nextInt();
        sc.close();
        total = angka1+angka2;
        System.out.println("Penjumlahan kedua angka = " + total);
    }
}