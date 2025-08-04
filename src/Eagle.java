import Interfaces.CanFly;

public class Eagle extends Animal implements CanFly{
    
    private String type;

    public Eagle(String name, Integer age, String gender, String type) {
        super(name, age, gender);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public void fly(){
        System.out.printf("%s esta volando%n" , getName());
    }

    public void squeal(){
        System.out.printf("%s esta chuillando%n", getName());
    }

    public boolean canPutEggs(){
        return getGender().equalsIgnoreCase("hembra");
    }

    @Override
    public void hunt() {
        System.out.println("El aguila " + getName() + " esta cazando con las garras");
    }

    @Override
    public void makeNoise() {
        squeal();
    }
}
