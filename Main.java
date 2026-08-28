class Animal {
    void play() {
        System.out.println("Animal is playing");
    }
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void play() {
        System.out.println("Dog is playing");
    }
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void play() {
        System.out.println("Cat is playing");
    }
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class Overriding {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.play();
        a.sound();

        Dog d = new Dog();
        d.play();
        d.sound();

        Cat c = new Cat();
        c.play();
        c.sound();
    }
}