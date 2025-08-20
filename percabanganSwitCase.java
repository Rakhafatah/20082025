import java.util.Scanner;

public class percabanganSwitCase {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan warna lampu bos");
        String lampu = input.next();

        switch (lampu) {
            case"merah" :
            System.out.println("Anda harus berhenti");

            break;
            case"kuning":
            System.out.println("Hati Hati bos");

            break;
            case"hijau":
            System.out.println("Jalan Bos");
                
                break;
            default:
            System.out.println("Salah ketik yaa");
                throw new AssertionError();
        }
    }
}
