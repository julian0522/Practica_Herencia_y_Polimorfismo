import Interfaces.CanSwin;

public class Fish extends Animal implements CanSwin{
    private String color;
    private Boolean fromSea;

    public Fish(String name, Integer age, String gender, String color, Boolean fromSea) {
        super(name, age, gender);
        this.color = color;
        this.fromSea = fromSea;
    }

    public String getColor() {
        return color;
    }

    public Boolean isFromSea() {
        return fromSea;
    }

    @Override
    public void swin(){
        System.out.printf("%s esta nadando%n", getName());
    }

    public boolean canPutEggs(){
        return getGender().equalsIgnoreCase("hembra");
    }

    @Override
    public void hunt() {
        System.out.printf("%s esta nadando cuendo ve a su presa y la caza%n", getName());
    }

    @Override
    public void makeNoise() {
        System.out.printf("%s es silencioso %n", getName());
    }
}
