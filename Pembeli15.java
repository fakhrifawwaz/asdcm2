public class Pembeli15 {
    int noAntrian;
    String namaPembeli;
    String noHp;

    //pointer dll
    Pembeli15 prev;
    Pembeli15 next;

    //konstruktor
    public Pembeli15(int noAntrian, String namaPembeli, String noHp) {
        this.noAntrian = noAntrian;
        this.namaPembeli = namaPembeli;
        this.noHp = noHp;
        this.prev = null;
        this.next = null;
    }
}