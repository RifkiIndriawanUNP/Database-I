import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BarangDAO dao = new BarangDAO();

        int pilih;

        do{

            System.out.println("\n==============================");
            System.out.println("      MENU TOKO RETAIL");
            System.out.println("==============================");
            System.out.println("1. Tampil Semua Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data");
            System.out.println("5. Hapus Data");
            System.out.println("0. Keluar");
            System.out.println("==============================");

            System.out.print("Pilihan : ");

            pilih = Integer.parseInt(input.nextLine());

            switch(pilih){

                case 1:
                    dao.tampil();
                    break;

                case 2:
                    dao.tambah();
                    break;

                case 3:
                    dao.cari();
                    break;

                case 4:
                    dao.ubah();
                    break;

                case 5:
                    dao.hapus();
                    break;

                case 0:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan salah.");

            }

        }while(pilih!=0);

    }

}