public abstract class Animal {
    
    /*
     *Una clase abstracta es es una clase que no se puede instanciar directamente y que está diseñada para 
     *ser extendida por otras clases. Sirve como una especie de "molde" para otras clases, y puede contener 
     *tanto métodos con implementación (normales) como métodos abstractos, es decir, métodos sin cuerpo que deben 
     *ser implementados por las clases hijas.
     */

    private String name;
    private Integer age;
    private String gender;

    public Animal(String name, Integer age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    protected void setName(String name) {
        this.name = name;
    }

    public void happyBirthday(){
        age++;
    }

    //* Mtodo concreto (con implementación) igualmente las clases hijas los pueden utilizar pero no es obligatorio 
    //* que cada clase hija tenga su propia implementacion a este metodo como si toca en los metodos abstractos
    public void hunt(){
        System.out.println("El animal esta cazando!.");
    }

    //* Las clases Abstractas pueden tenber metodos sin implemntacion (IMPORTANTE)
    public abstract void makeNoise();
}
