import Interfaces.CanRun;

public class Lion extends Animal implements CanRun{

    private String color;

    public Lion(String name, Integer age, String gender, String color) {
        super(name, age, gender);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void roar() {
        System.out.printf("%s esta rugiendo%n", getName());
    }

    @Override
    public void run() {
        System.out.printf("%s esta corriendo%n", getName());
    }

    @Override
    public void hunt() {
        System.out.println("El leon " + getName() + " esta cazando con su mordida");
    }

    @Override
    public void makeNoise() {
        roar();
    }
}
