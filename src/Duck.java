import Interfaces.CanFly;
import Interfaces.CanRun;
import Interfaces.CanSwin;

public class Duck extends Animal implements CanFly, CanRun, CanSwin{
    private String color;

    public Duck(String name, Integer age, String gender, String color) {
        super(name, age, gender);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public boolean canPutEggs(){
        return getGender().equalsIgnoreCase("hembra");
    }

    @Override
    public void run() {
        System.out.printf("%s esta corriendo%n", getName());
    }

    @Override
    public void swin(){
        System.out.printf("%s esta nadando%n", getName());
    }

    @Override
    public void hunt() {
        System.out.printf("%s va nadando, y clava la cabeza en el agua %n", getName());
    }

    @Override
    public void makeNoise() {
        System.out.printf("%s Hace Cuak Cuak %n", getName());
    }

    @Override
    public void fly() {
        System.out.printf("%s esta volando %n", getName());
    }
}
