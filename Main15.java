import java.util.Scanner;
public class Main15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AntrianDLL15 antrian = new AntrianDLL15();
        PesananDLL15 pesanan = new PesananDLL15();

        //data awal sesuai jobsheet
        antrian.tambahAntrian("Ainra", "08224500000");
        antrian.tambahAntrian("Danra", "08224511111");
        antrian.tambahAntrian("Sanri", "08224522222");
        antrian.tambahAntrian("Vania", "08422234556");

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); 

            switch (pilihan) {
                case 1:
                    // Tambah Antrian
                    System.out.print("Nama Pembeli: ");
                    String nama = sc.nextLine();
                    System.out.print("No. HP: ");
                    String noHp = sc.nextLine();
                    int noUrut = antrian.tambahAntrian(nama, noHp);
                    System.out.println("Antrian berhasil ditambahkan. No. Urut: " + noUrut);
                    break;
                case 2:
                    //cetak antrian
                    antrian.cetakAntrian();
                    break;
                case 3:
                    //hapus antrian dan input pesanan
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong!");
                        break;
                    }
                    Pembeli15 dipanggil = antrian.getHead();
                    System.out.println("Memanggil: " + dipanggil.namaPembeli + " (No. " + dipanggil.noAntrian + ")");

                    //input pesanan
                    System.out.print("Kode Pesanan: ");
                    int kode = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nama Pesanan: ");
                    String namaMakanan = sc.nextLine();
                    System.out.print("Harga: ");
                    int hargaMakanan = sc.nextInt();
                    sc.nextLine();

                    //simpan pesanan,lalu hapus antrian
                    pesanan.tambahPesanan(kode, namaMakanan, hargaMakanan, dipanggil.namaPembeli);
                    antrian.hapusAntrian();
                    break;
                case 4:
                    //laporan pesanan
                    pesanan.laporanPesanan();
                    break;
                
                case 0:
                    System.out.println("Terima kasih! Program selesai.");
                    break;
            
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }

            System.out.println();

        } while (pilihan != 0);

        sc.close();
    }
    private static void tampilkanMenu() {
        System.out.println("==============================");
        System.out.println("SISTEM ANTRIAN ROYAL DELISH");
        System.out.println("==============================");
        System.out.println("1. Tambah Antrian");
        System.out.println("2. Cetak Antrian");
        System.out.println("3. Hapus Antrian & Input Pesanan");
        System.out.println("4. Laporan Pesanan");
        System.out.println("0. Keluar");
    }
}

