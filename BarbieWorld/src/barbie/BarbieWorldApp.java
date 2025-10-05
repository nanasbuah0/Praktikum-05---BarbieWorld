package barbie;

public class BarbieWorldApp {
    // Warna ANSI
    public static final String RESET = "\u001B[0m";
    public static final String PINK = "\u001B[95m";
    public static final String PURPLE = "\u001B[94m";
    public static final String BLUE = "\u001B[96m";
    public static final String YELLOW = "\u001B[93m";

    public static void main(String[] args) {
        BarbieWorldCharacter princess = new PrincessBarbie("Barbie", "golden crown");
        BarbieWorldCharacter fairy = new FairyBarbie("Barbie", "pink wings");
        BarbieWorldCharacter mermaid = new MermaidBarbie("Barbie", "sparkling blue tail");

        // ✨ Intro
        System.out.println(YELLOW + "✨ Hi, I'm Princess Barbie wearing a golden crown! 👑" + RESET);
        System.out.println(PINK + "✨ I'm Fairy Barbie with beautiful pink wings! 🧚‍♀️" + RESET);
        System.out.println(BLUE + "✨ I'm Mermaid Barbie with a sparkling blue tail! 🧜‍♀️\n" + RESET);

        // 💖 Special Abilities
        System.out.println(PINK + "💖 Princess Barbie leads the royal kingdom with kindness and love!" + RESET);
        System.out.println(PURPLE + "💖 Fairy Barbie heals her friends with magical fairy dust!" + RESET);
        System.out.println(BLUE + "💖 Mermaid Barbie sings with a magical voice and controls the ocean waves! 🌊🎶" + RESET);
        System.out.println();

        // 👗 Fashion Style (Polymorphism Overloading)
        System.out.println(YELLOW + "👗 Barbie is wearing Ball gown ✨" + RESET);
        System.out.println(YELLOW + "👗 Barbie is wearing Ball gown with a diamond necklace 💎" + RESET);
        System.out.println();

        // 💃 Interface Actions
        System.out.println(PINK + "💃 Princess Barbie is dancing gracefully in the royal ballroom... wooo! 🎶" + RESET);
        System.out.println(PURPLE + "🧚 Fairy Barbie flies happily through the enchanted forest, sprinkling magic dust 🌸" + RESET);
        System.out.println(BLUE + "🌊 Mermaid Barbie swims joyfully under the sea with dolphins and fishes 🐬🐠" + RESET);
    }
}
