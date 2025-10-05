package barbie;

public class FairyBarbie extends BarbieWorldCharacter implements CanFly {
    String wingColor;

    public FairyBarbie(String name, String wingColor) {
        super(name);
        this.wingColor = wingColor;
    }

    @Override
    void introduce() {
        System.out.println("✨ I'm Fairy Barbie with beautiful " + wingColor + " wings! 🧚‍♀️");
    }

    @Override
    void specialAbility() {
        System.out.println("💖 Fairy Barbie heals her friends with magical fairy dust!");
    }

    @Override
    public void fly() {
        System.out.println("🧚 Fairy Barbie flies happily through the enchanted forest, sprinkling magic dust 🌸");
    }
}
