public class AntrianDLL15 {
    
    private Pembeli15 head;
    private Pembeli15 tail;
    private int counterAntrian;

    public AntrianDLL15() {
        this.head = null;
        this.tail = null;
        this.counterAntrian = 0;
    }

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

    //hapus antrian
    public Pembeli15 hapusAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong, tidak ada yang bisa dihapus.");
            return null;
        }
        Pembeli15 dihapus = head;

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

    public boolean isEmpty() {
        return head == null;
    }

    public Pembeli15 getHead() {
        return head;
    }
}
