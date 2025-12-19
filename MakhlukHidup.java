public abstract class MakhlukHidup {
    protected String nama;

    public MakhlukHidup(String nama) {
        this.nama = nama;
    }

    public void bernapas() {
        System.out.println(nama + " sedang bernapas");
    }

    public abstract void tumbuh();
}
