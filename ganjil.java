public class ganjil {
    public static void main(String[] args) {
        int jumlah = 0;
        for (int angka = 1; angka <= 5; angka++){
            if (angka % 2 != 0){
                System.out.println(angka + " adalah bilangan ganjil");
                jumlah += angka;
            }
        }
        System.out.println("Hasil penjumlahan semuanya");
    }
}
