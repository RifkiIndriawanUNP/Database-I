import java.sql.*;
import java.util.Scanner;

public class BarangDAO {

    Scanner input = new Scanner(System.in);

    Connection conn = Database.connect();

    public void tampil(){

        try{

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM barang");

            System.out.println("\n====================================================");
            System.out.printf("%-5s %-10s %-20s %-10s %-10s\n",
                    "No","Kode","Nama","Harga","Stok");
            System.out.println("====================================================");

            int no=1;

            while(rs.next()){

                System.out.printf("%-5d %-10s %-20s %-10d %-10d\n",
                        no++,
                        rs.getString("kode"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga"),
                        rs.getInt("stok"));

            }

            System.out.println("====================================================");

        }catch(Exception e){
            System.out.println(e.getMessage());

        }

    }

    public void tambah(){

        try{

            System.out.print("Kode : ");
            String kode=input.nextLine();

            System.out.print("Nama : ");
            String nama=input.nextLine();

            System.out.print("Harga : ");
            int harga=Integer.parseInt(input.nextLine());

            System.out.print("Stok : ");
            int stok=Integer.parseInt(input.nextLine());

            PreparedStatement ps=conn.prepareStatement(
                    "INSERT INTO barang VALUES(?,?,?,?)");

            ps.setString(1,kode);
            ps.setString(2,nama);
            ps.setInt(3,harga);
            ps.setInt(4,stok);

            ps.executeUpdate();

            System.out.println("Data berhasil ditambah.");

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void cari(){

        try{

            System.out.print("Masukkan kode : ");

            String kode=input.nextLine();

            PreparedStatement ps=conn.prepareStatement(
                    "SELECT * FROM barang WHERE kode=?");

            ps.setString(1,kode);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                System.out.println("Kode  : "+rs.getString("kode"));
                System.out.println("Nama  : "+rs.getString("nama_barang"));
                System.out.println("Harga : "+rs.getInt("harga"));
                System.out.println("Stok  : "+rs.getInt("stok"));

            }else{

                System.out.println("Data tidak ditemukan.");

            }

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void ubah(){

        try{

            System.out.print("Kode Barang : ");

            String kode=input.nextLine();

            System.out.print("Nama Baru : ");

            String nama=input.nextLine();

            System.out.print("Harga Baru : ");

            int harga=Integer.parseInt(input.nextLine());

            System.out.print("Stok Baru : ");

            int stok=Integer.parseInt(input.nextLine());

            PreparedStatement ps=conn.prepareStatement(

                    "UPDATE barang SET nama_barang=?,harga=?,stok=? WHERE kode=?"

            );

            ps.setString(1,nama);
            ps.setInt(2,harga);
            ps.setInt(3,stok);
            ps.setString(4,kode);

            ps.executeUpdate();

            System.out.println("Data berhasil diubah.");

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

    public void hapus(){

        try{

            System.out.print("Kode Barang : ");

            String kode=input.nextLine();

            PreparedStatement ps=conn.prepareStatement(

                    "DELETE FROM barang WHERE kode=?"

            );

            ps.setString(1,kode);

            ps.executeUpdate();

            System.out.println("Data berhasil dihapus.");

        }catch(Exception e){

            System.out.println(e.getMessage());

        }

    }

}