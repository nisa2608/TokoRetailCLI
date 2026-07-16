import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Barang {

    Connection conn;

    public Barang() {
        conn = Database.getConnection();
    }

    public void tampilData() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM barang");

            System.out.println("\n===============================");
            System.out.println("DAFTAR BARANG TOKO RETAIL");
            System.out.println("===============================");
            System.out.printf("%-5s %-20s %-10s %-10s\n",
                    "Kode", "Nama Barang", "Harga", "Stok");
            System.out.println("------------------------------------------------------");

            int jumlah = 0;

            while (rs.next()) {
                System.out.printf("%-5s %-20s %-10d %-10d\n",
                        rs.getString("kode"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga"),
                        rs.getInt("stok"));

                jumlah++;
            }

            System.out.println("------------------------------------------------------");
            System.out.println("Total : " + jumlah + " barang");

            rs.close();
            st.close();

        } catch (Exception e) {
            System.out.println("Gagal menampilkan data!");
            System.out.println(e.getMessage());
        }
    }

    public void tambahData() {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Kode          : ");
            String kode = input.nextLine();

            System.out.print("Nama Barang   : ");
            String nama = input.nextLine();

            System.out.print("Harga         : ");
            int harga = Integer.parseInt(input.nextLine());

            System.out.print("Stok          : ");
            int stok = Integer.parseInt(input.nextLine());

            String sql = "INSERT INTO barang(kode,nama_barang,harga,stok) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kode);
            ps.setString(2, nama);
            ps.setInt(3, harga);
            ps.setInt(4, stok);

            ps.executeUpdate();

            System.out.println("Data berhasil ditambahkan.");

            ps.close();

        } catch (Exception e) {
            System.out.println("Gagal menambah data!");
            System.out.println(e.getMessage());
        }
    }

    public void cariData() {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan kode barang : ");
            String kode = input.nextLine();

            String sql = "SELECT * FROM barang WHERE kode=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kode);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nData Ditemukan");
                System.out.println("-------------------------");
                System.out.println("Kode         : " + rs.getString("kode"));
                System.out.println("Nama Barang  : " + rs.getString("nama_barang"));
                System.out.println("Harga        : " + rs.getInt("harga"));
                System.out.println("Stok         : " + rs.getInt("stok"));
            } else {
                System.out.println("Data tidak ditemukan.");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Gagal mencari data!");
            System.out.println(e.getMessage());
        }
    }

    public void ubahData() {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan kode barang yang akan diubah : ");
            String kode = input.nextLine();

            String cek = "SELECT * FROM barang WHERE kode=?";
            PreparedStatement psCek = conn.prepareStatement(cek);
            psCek.setString(1, kode);

            ResultSet rs = psCek.executeQuery();

            if (rs.next()) {
                System.out.print("Nama Barang Baru : ");
                String nama = input.nextLine();

                System.out.print("Harga Baru       : ");
                int harga = Integer.parseInt(input.nextLine());

                System.out.print("Stok Baru        : ");
                int stok = Integer.parseInt(input.nextLine());

                String sql = "UPDATE barang SET nama_barang=?, harga=?, stok=? WHERE kode=?";

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nama);
                ps.setInt(2, harga);
                ps.setInt(3, stok);
                ps.setString(4, kode);

                ps.executeUpdate();

                System.out.println("Data berhasil diubah.");

                ps.close();
            } else {
                System.out.println("Data tidak ditemukan.");
            }

            rs.close();
            psCek.close();

        } catch (Exception e) {
            System.out.println("Gagal mengubah data!");
            System.out.println(e.getMessage());
        }
    }

    public void hapusData() {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan kode barang yang akan dihapus : ");
            String kode = input.nextLine();

            String sql = "DELETE FROM barang WHERE kode=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kode);

            int hasil = ps.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data berhasil dihapus.");
            } else {
                System.out.println("Data tidak ditemukan.");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println("Gagal menghapus data!");
            System.out.println(e.getMessage());
        }
    }
}