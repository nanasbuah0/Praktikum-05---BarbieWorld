package barbie;

public class PrincessBarbie extends BarbieWorldCharacter implements CanDance {
    String crownType;

    public PrincessBarbie(String name, String crownType) {
        super(name);
        this.crownType = crownType;
    }

    @Override
    void introduce() {
        System.out.println("✨ Hi, I'm Princess Barbie wearing a " + crownType + " crown! 👑");
    }

    @Override
    void specialAbility() {
        System.out.println("💖 Princess Barbie leads the royal kingdom with kindness and love!");
    }

    @Override
    public void dance() {
        System.out.println("💃 Princess Barbie is dancing gracefully in the royal ballroom... wooo! 🎶");
    }
}
