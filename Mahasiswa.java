public class Mahasiswa extends Manusia {

    public Mahasiswa(String nama) {
        super(nama);
    }

    @Override
    public void tumbuh() {
        System.out.println(nama + " berkembang dengan belajar");
    }

    @Override
    public void berbicara() {
        System.out.println(nama + " sedang berdiskusi");
    }
}
