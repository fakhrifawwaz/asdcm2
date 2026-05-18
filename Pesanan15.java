public class Pesanan15 {

    int kodePesanan;
    String namaPesanan;
    int harga;
    String namaPembeli;

    //pointer dll
    Pesanan15 prev;
    Pesanan15 next;

    //konstruktor
    public Pesanan15(int kodePesanan, String namaPesanan, int harga, String namaPembeli) {
        this.kodePesanan = kodePesanan;
        this.namaPesanan = namaPesanan;
        this.harga = harga;
        this.namaPembeli = namaPembeli;
        this.prev = null;
        this.next = null;
    }
}
