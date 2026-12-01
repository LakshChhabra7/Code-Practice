interface Animals {
    void Food();
}
class Animal {
    String name;
    int age;
    String sound;

    public void says() {
        System.out.println("It says: " + sound);
    } 
}

class Dogs extends Animal implements Animals {
    Dogs() {
        name = "Labrador";
        sound = "Woof";
    }
    public void Food() {
        System.out.print("Dog eats: Dog food");
    }
}
class AbstractClass {
    public static void main(String[] args) {
        Dogs d = new Dogs();

        d.says();
        d.Food();
    }
}
