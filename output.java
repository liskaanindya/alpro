import java.util.Scanner;

public class output {
    public static void main(String[] args) {
        int Bilangan;
        Scanner scan = new Scanner(System.in);

        System.out.print("Bilangan -1: ");
        awal = scan.nextInt();
        System.out.print("Bilangan -2 : ");
        akhir = scan.nextInt();

        System.out.print("Bilangan genap antara "+ awal + " dan "+ akhir + " = ");
        for(int x = awal; x <= akhir; x++){
            if(x % 2 == 0 ){
                System.out.print(x + " ");
        
    
}
