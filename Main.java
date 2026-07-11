class Animal{
    String name;
    int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;

    }
    public void makeSound() {
        System.out.println("The animal makes this sound");
    }
}

class Dog extends Animal{
    String breed;
    
    public Dog(String name, int age, String breed){
        super(name, age);
        this.breed = breed;
    }
    @Override
    public void makeSound(){
        System.out.println("The dog barks");
    }
}

class Cat extends Animal{ String breed;
    boolean isIndoor;
    
    public Cat(String name, int age, boolean isIndoor){
        super(name, age);
        this.isIndoor = isIndoor;
    }
    @Override
    public void makeSound(){
        System.out.println("The cat meows");
    }
}

public class Main{
    public static void main(String[] args){
        Animal a1 = new Dog("Rex",6, "German Shepherd");
        Animal a2 = new Cat("Sammy", 4, true);
        a1.makeSound();
        a2.makeSound();        
    }

}