public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void tumbuh() {
        System.out.println(nama + " tumbuh dengan makan dan tidur");
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " berjalan dengan empat kaki");
    }
}
