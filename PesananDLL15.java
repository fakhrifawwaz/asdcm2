public class PesananDLL15 {

    Pesanan15 head;
    Pesanan15 tail;
    int totalPendapatan;

    public PesananDLL15() {
        head = null;
        tail = null;
        totalPendapatan = 0;
    }

    //tambah pesanan
    // Kompleksitas O(1) - tambah di tail
    public void tambahPesanan(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {

        Pesanan15 baru = new Pesanan15(kodePesanan, namaPesanan, harga, namaPembeli);

        totalPendapatan = totalPendapatan + harga;

        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            baru.prev = tail;   
            tail.next = baru;   
            tail = baru;        
        }

        System.out.println(namaPembeli + " telah memesan " + namaPesanan);
    }

    //laporan pesanan
    // Kompleksitas O(n^2) - bubble sort (di method laporanPesanan Anda)
    public void laporanPesanan() {

        System.out.println("=== LAPORAN PESANAN (URUT NAMA PESANAN) ===");

        if (head == null) {
            System.out.println("Belum ada pesanan.");
            return;
        }

        int jumlah = 0;
        Pesanan15 hitung = head;
        while (hitung != null) {
            jumlah++;
            hitung = hitung.next;
        }

        for (int i = 0; i < jumlah; i++) {

            Pesanan15 sekarang = head;

            while (sekarang != null && sekarang.next != null) {

                if (sekarang.namaPesanan.compareTo(sekarang.next.namaPesanan) > 0) {
                    //tukar kodePesanan
                    int simpanKode       = sekarang.kodePesanan;
                    sekarang.kodePesanan = sekarang.next.kodePesanan;
                    sekarang.next.kodePesanan = simpanKode;

                    //tukar namaPesanan
                    String simpanNama       = sekarang.namaPesanan;
                    sekarang.namaPesanan    = sekarang.next.namaPesanan;
                    sekarang.next.namaPesanan = simpanNama;

                    //tukar harga
                    int simpanHarga    = sekarang.harga;
                    sekarang.harga     = sekarang.next.harga;
                    sekarang.next.harga = simpanHarga;

                    //tukar namaPembeli
                    String simpanPembeli       = sekarang.namaPembeli;
                    sekarang.namaPembeli        = sekarang.next.namaPembeli;
                    sekarang.next.namaPembeli   = simpanPembeli;
                }

                sekarang = sekarang.next;
            }
        }

        System.out.printf("%-15s %-25s %s%n", "Kode Pesanan", "Nama Pesanan", "Harga");

        int total = 0;
        Pesanan15 cetak = head;
        while (cetak != null) {
            System.out.printf("%-15d %-25s %d%n",
                    cetak.kodePesanan, cetak.namaPesanan, cetak.harga);
            total = total + cetak.harga;
            cetak = cetak.next;
        }

        System.out.println("----------------------------------------------");
        System.out.println("Total Pendapatan : Rp " + total);
    }

    public int getTotalPendapatan() {
        int total = 0;
        Pesanan15 curr = head;
        while (curr != null) {
            total += curr.harga;
            curr = curr.next;
        }
    return total;
    }

    // Kompleksitas O(n) - linear search
    public void hapusPesanan(int kode) {
    Pesanan15 current = head;
        while (current != null) {
            if (current.kodePesanan == kode) {
                if(head == tail) {
                    head = tail = null;
                }
                else if (current == head) {
                    head = head.next;
                    head.prev = null;
                }
                else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                }
                else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                totalPendapatan -= current.harga;
                System.out.println("Pesanan dengan kode " + kode + " (" + current.namaPesanan + ") dihapus.");
                return;
            }
            current = current.next;
        }
        System.out.println("Kode pesanan " + kode + " tidak ditemukan.");
    }



    
    public boolean isEmpty() {
        if (head == null) {
            return true;
        } else {
            return false;
        }
    }
}