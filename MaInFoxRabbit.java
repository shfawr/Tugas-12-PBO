public class MainFoxRabbit {
    public static void main(String[] args) {

        Rabbit r1 = new Rabbit("Rabbit-1");
        Fox f1 = new Fox("Fox-1");

        r1.act();
        f1.act();

        f1.eat(r1);
    }
}
