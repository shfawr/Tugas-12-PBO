public class Pohon extends Tumbuhan {

    public Pohon(String nama) {
        super(nama);
    }

    @Override
    public void tumbuh() {
        System.out.println(nama + " tumbuh menjadi besar");
    }

    @Override
    public void fotosintesis() {
        System.out.println(nama + " melakukan fotosintesis");
    }
}
