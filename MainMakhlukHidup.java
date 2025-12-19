public class MainMakhlukHidup {
    public static void main(String[] args) {

        MakhlukHidup m1 = new Mahasiswa("Alya");
        MakhlukHidup m2 = new Kucing("Milo");
        MakhlukHidup m3 = new Pohon("Mangga");

        m1.bernapas();
        m1.tumbuh();

        m2.bernapas();
        m2.tumbuh();

        m3.bernapas();
        m3.tumbuh();
    }
}
