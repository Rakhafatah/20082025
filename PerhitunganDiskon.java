import java.util.Scanner;

public class PerhitunganDiskon {
    public static void main(String[] args) {
      double totalbeli,diskon,hargaakhir,bayar,kembalian;
      
      Scanner input = new Scanner(System.in);
      System.out.println("Masukkan Total Pembelian");
      totalbeli = input.nextDouble();

      if(totalbeli > 500000){
        System.out.println("Mendapatkan diskon 20%");
        diskon = (0.2)*totalbeli;
      }else if(totalbeli > 300000){
        System.out.println("Mendapat diskon 15%");
        diskon = (0.15)*totalbeli;
      }else if(totalbeli > 100000){
        System.out.println("Mendapatkan diskon 10%");
        diskon =(0.1)*totalbeli;
      }else{
        System.out.println("Tidak mendapat diskon");
        diskon=0;
      }

        hargaakhir = totalbeli - diskon;
        System.out.println("Harga akhir"+hargaakhir);
        System.out.println("Masukkan Pembayaran");
        bayar = input.nextDouble();
        kembalian = bayar-hargaakhir;
        System.out.println("Kembalian Anda"+kembalian);
    

    }
}
