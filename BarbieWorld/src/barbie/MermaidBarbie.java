package barbie;

public class MermaidBarbie extends BarbieWorldCharacter implements CanSwim {
    String tailColor;

    public MermaidBarbie(String name, String tailColor) {
        super(name);
        this.tailColor = tailColor;
    }

    @Override
    void introduce() {
        System.out.println("✨ I'm Mermaid Barbie with a " + tailColor + " tail! 🧜‍♀️");
    }

    @Override
    void specialAbility() {
        System.out.println("💖 Mermaid Barbie sings with a magical voice and controls the ocean waves! 🌊🎶");
    }

    @Override
    public void swim() {
        System.out.println("🌊 Mermaid Barbie swims joyfully under the sea with dolphins and fishes 🐬🐠");
    }
}
