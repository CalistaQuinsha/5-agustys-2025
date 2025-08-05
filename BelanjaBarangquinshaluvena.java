import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class BelanjaBarangquinshaluvena {
    public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    System.out.println("Masukkan Nama Barang 1");
    String barang = input.nextLine();
    System.out.println("Harga Barang 1");
    double Harga = input.nextDouble();
    System.out.println("Masukkan Nama Barang 2");
    String Barang = input.next();
    System.out.println("Harga Barang 2");
    double harga = input.nextDouble();

    System.out.println("==========================");
    System.out.println("Barang 1"+barang);
    System.out.println("Barang 2"+Barang);
    }

}
