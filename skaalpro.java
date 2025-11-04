import java.util.Scanner;
public class skaalpro {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print(s:"Total belanja anda: ");
        int total = scanner.nextInt();
        float diskon = 0f
        if(total < 10000){
            diskon = 0;
        } else if(total < 20000){
            diskon = 0.1f * total;
        } else {
            diskon = 0.2f * total;
        }
        System.out.println("Diskon belanja Anda = "+diskon);


}
 