public class Rabbit extends Animal {

    public Rabbit(String nama) {
        super(nama);
    }

    @Override
    public void act() {
        if (alive) {
            System.out.println(nama + " bergerak mencari makan");
        }
    }
}
