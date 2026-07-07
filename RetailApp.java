import java.sql.*;
import java.util.Scanner;

public class RetailApp {

    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/toko_ritel";
    static final String USER = "root";
    static final String PASS = "";

    static Connection conn;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName(JDBC_DRIVER);

            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            System.out.println("Berhasil terhubung ke database!");

            int pilihan;

            do {
                System.out.println("\n===== TOKO RETAIL =====");
                System.out.println("1. Tampil Data");
                System.out.println("2. Tambah Data");
                System.out.println("3. Cari Data");
                System.out.println("4. Ubah Data");
                System.out.println("5. Hapus Data");
                System.out.println("0. Keluar");
                System.out.print("Pilih : ");

                pilihan = sc.nextInt();
                sc.nextLine();

                switch (pilihan) {
                    case 1:
                        tampilData();
                        break;
                    case 2:
                        tambahData();
                        break;
                    case 3:
                        cariData();
                        break;
                    case 4:
                        ubahData();
                        break;
                    case 5:
                        hapusData();
                        break;
                    case 0:
                        System.out.println("Program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak tersedia.");
                }

            } while (pilihan != 0);

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void tampilData() throws SQLException {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM tbl_barang");

        System.out.println("\n===== DATA BARANG =====");

        while (rs.next()) {
            System.out.println(
                    rs.getString("kode_barang") + " | " +
                    rs.getString("nama_barang") + " | " +
                    rs.getInt("harga_barang") + " | " +
                    rs.getInt("stok_barang"));
        }
    }

    static void tambahData() throws SQLException {

        System.out.print("Kode : ");
        String kode = sc.nextLine();

        System.out.print("Nama : ");
        String nama = sc.nextLine();

        System.out.print("Harga : ");
        int harga = sc.nextInt();

        System.out.print("Stok : ");
        int stok = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO tbl_barang VALUES(?,?,?,?)");

        ps.setString(1, kode);
        ps.setString(2, nama);
        ps.setInt(3, harga);
        ps.setInt(4, stok);

        ps.executeUpdate();

        System.out.println("Data berhasil ditambah.");
    }

    static void cariData() throws SQLException {

        System.out.print("Kode Barang : ");
        String kode = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM tbl_barang WHERE kode_barang=?");

        ps.setString(1, kode);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Nama : " + rs.getString("nama_barang"));
            System.out.println("Harga : " + rs.getInt("harga_barang"));
            System.out.println("Stok : " + rs.getInt("stok_barang"));
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }

    static void ubahData() throws SQLException {

        System.out.print("Kode : ");
        String kode = sc.nextLine();

        System.out.print("Nama Baru : ");
        String nama = sc.nextLine();

        System.out.print("Harga Baru : ");
        int harga = sc.nextInt();

        System.out.print("Stok Baru : ");
        int stok = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "UPDATE tbl_barang SET nama_barang=?,harga_barang=?,stok_barang=? WHERE kode_barang=?");

        ps.setString(1, nama);
        ps.setInt(2, harga);
        ps.setInt(3, stok);
        ps.setString(4, kode);

        if (ps.executeUpdate() > 0)
            System.out.println("Data berhasil diubah.");
        else
            System.out.println("Data tidak ditemukan.");
    }

    static void hapusData() throws SQLException {

        System.out.print("Kode Barang : ");
        String kode = sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM tbl_barang WHERE kode_barang=?");

        ps.setString(1, kode);

        if (ps.executeUpdate() > 0)
            System.out.println("Data berhasil dihapus.");
        else
            System.out.println("Data tidak ditemukan.");
    }
}