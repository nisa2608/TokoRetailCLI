import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Barang barang = new Barang();

        int pilihan;

        do {

            System.out.println("\n===========================");
            System.out.println("     MENU TOKO RETAIL");
            System.out.println("===========================");
            System.out.println("1. Tampil Semua Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data");
            System.out.println("5. Hapus Data");
            System.out.println("0. Keluar");
            System.out.print("Pilihan : ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    barang.tampilData();
                    break;

                case 2:
                    barang.tambahData();
                    break;

                case 3:
                    barang.cariData();
                    break;

                case 4:
                    barang.ubahData();
                    break;

                case 5:
                    barang.hapusData();
                    break;

                case 0:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");

            }

        } while (pilihan != 0);

        input.close();

    }

}