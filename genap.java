import java.util.Scanner;

public class genap {
    public static void main(String[] args) {
        int awal,akhir;
        Scanner scan = new Scanner(System.in);

        System.out.print("Range awal: ");
        awal = scan.nextInt();
        System.out.print("Range akhir: ");
        akhir = scan.nextInt();

        System.out.print("Bilangan genap antara "+ awal + " dan "+ akhir + " = ");
        for(int x = awal; x <= akhir; x++){
            if(x % 2 == 0 ){
                System.out.print(x + " ");
        
            }         
        }
    }
    
}

