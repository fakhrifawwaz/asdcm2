public class AntrianDLL15 {
    
    private Pembeli15 head;
    private Pembeli15 tail;
    private int counterAntrian;

    public AntrianDLL15() {
        this.head = null;
        this.tail = null;
        this.counterAntrian = 0;
    }
    // Kompleksitas O(1) - hanya manipulasi pointer
    //tambah antrian
    public int tambahAntrian(String namaPembeli, String noHp) {
        counterAntrian++;
        Pembeli15 baru = new Pembeli15(counterAntrian, namaPembeli, noHp);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
        return counterAntrian;
    }

    //cetak antrian
    public void cetakAntrian() {
        System.out.println("Antrian Pembeli:");

        if (head == null) {
            System.out.println("Antrian kosong.");
            return;
        }

        System.out.printf("%-12s %-20s %s%n", "No Antrian", "Nama", "No HP");
        Pembeli15 current = head;
        while (current != null) {
            System.out.printf("%-12d %-20s %s%n", current.noAntrian, current.namaPembeli, current.noHp);
            current = current.next;
        }
    }    

    // Kompleksitas O(1) - hapus head
    //hapus antrian
    public Pembeli15 hapusAntrian() {
    if (head == null) {
        System.out.println("Antrian kosong, tidak ada yang bisa dihapus.");
        return null;
    }
    Pembeli15 dihapus = head;
    System.out.println(dihapus.namaPembeli + " (No. " + dihapus.noAntrian + ") telah selesai.");

    if (head == tail) {
        head = null;
        tail = null;
    } else {
        head = head.next;
        head.prev = null;
    }
    dihapus.next = null;
    dihapus.prev = null;
    return dihapus;
    }

    // Kompleksitas O(n) - sequential search
    public void cariPembeli(String nama) {
    Pembeli15 current = head;
    int posisi = 1;
    while (current != null) {
        if (current.namaPembeli.equalsIgnoreCase(nama)) {
            System.out.println("Pembeli ditemukan!");
            System.out.println("No Antrian : " + current.noAntrian);
            System.out.println("Nama       : " + current.namaPembeli);
            System.out.println("No HP      : " + current.noHp);
            return;
            }
            current = current.next;
            posisi++;
        }
        System.out.println("Pembeli dengan nama '" + nama + "' tidak ditemukan.");
    }

    // Kompleksitas O(n^2) - insertion sort pada linked list
    public void sortAntrian() {
        if (head == null || head.next == null) return;

        for (Pembeli15 i = head.next; i != null; i = i.next) {
            Pembeli15 j = i;
            while (j.prev != null && j.namaPembeli.compareTo(j.prev.namaPembeli) < 0) {
                // Tukar data (noAntrian, nama, noHp)
                int tempNo = j.noAntrian;
                j.noAntrian = j.prev.noAntrian;
                j.prev.noAntrian = tempNo;

                String tempNama = j.namaPembeli;
                j.namaPembeli = j.prev.namaPembeli;
                j.prev.namaPembeli = tempNama;

                String tempHp = j.noHp;
                j.noHp = j.prev.noHp;
                j.prev.noHp = tempHp;

                j = j.prev;
            }
        }
        System.out.println("Antrian telah diurutkan berdasarkan nama (A-Z).");
    }

    

    public boolean isEmpty() {
        return head == null;
    }

    public Pembeli15 getHead() {
        return head;
    }
}
