public class Fox extends Animal {

    public Fox(String nama) {
        super(nama);
    }

    @Override
    public void act() {
        if (alive) {
            System.out.println(nama + " berburu kelinci");
        }
    }

    public void eat(Rabbit r) {
        if (r.isAlive()) {
            r.setDead();
            System.out.println(nama + " memakan " + r.nama);
        }
    }
}
