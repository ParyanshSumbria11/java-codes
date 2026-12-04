class Animal {
    public Animal reproduce() {
        System.out.println("Animal reproduces an Animal");
        return new Animal();
    }

    public void makeSound() {
        System.out.println("Generic animal sound");
    }

    public void makeSound(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Generic animal sound");
        }
    }
}

class Dog extends Animal {
    @Override
    public Dog reproduce() {
        System.out.println("Dog reproduces a Dog");
        return new Dog();
    }

    @Override
    public void makeSound() {
        System.out.println("Bark");
    }

    public void makeSound(String mood) {
        System.out.println("Bark (" + mood + ")");
    }
}

public class CS3P7 {
    public static void main(String[] args) {
        Animal animalRef = new Dog();
        Animal offspring1 = animalRef.reproduce();
        offspring1.makeSound();

        Dog dogRef = new Dog();
        Dog offspring2 = dogRef.reproduce();
        offspring2.makeSound("Happy");
        offspring2.makeSound(2);
    }
}
