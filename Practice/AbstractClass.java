
interface Animals {
    void Food();
}
class Animal {
    String name;
    int age;
    String sound;

    void says() {
        System.out.println("It says: " + sound);
    } 
}

class Dogs extends Animal implements Animals {
    Dog() {
        String name = "Labrador";
        String sound = "Woof";
    }
}
class AbstractClass {
    public static void main(String[] args) {
        Dog d = new Dog();
        says();
    }
}