package barbie;

public abstract class BarbieWorldCharacter {
    String name;

    BarbieWorldCharacter(String name) {
        this.name = name;
    }

    // Abstract methods
    abstract void introduce();
    abstract void specialAbility();

    // Polymorphism - Overloading
    void fashionStyle(String dress) {
        System.out.println("👗 " + name + " is wearing " + dress + " ✨");
    }

    void fashionStyle(String dress, String accessory) {
        System.out.println("👗 " + name + " is wearing " + dress + " with a " + accessory + " 💎");
    }
}
