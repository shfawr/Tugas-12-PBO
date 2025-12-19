public abstract class Animal {
    protected String nama;
    protected boolean alive = true;

    public Animal(String nama) {
        this.nama = nama;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setDead() {
        alive = false;
        System.out.println(nama + " mati");
    }

    public abstract void act();
}
