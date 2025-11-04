import java.util.Scanner;
public class luas {
    public static void main(String[] args) {
        int pilihan = menu();
        switch(pilihan){
            case 1:
                luas lingkaran();
                break;
            case 2:
                int luasPersegi = luasPersegi();
                System.out.println("Luas Persegi = "+luasPersegi);
                break;
            default:
                System.out.println("Pilihan anda tidak tersedia");
                break;   
        }  
    }
}

public static int menu(){
    System.out.println("1. Luas Lingkaran");
    System.out.println("Luas Persegi");
    System.out.print("Pilihan Anda: ");
    Scanner scan = new Scanner(System.in);
    int pilihan = scan.nextInt();
    return pilihan;
}

public static void LuasLingkaran(){
    Scanner scan = new Scanner(System.in);
    System.out.print("jari-jari: ");
    
    
}
