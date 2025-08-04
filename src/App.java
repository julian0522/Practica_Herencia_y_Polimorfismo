public class App {
    public static void main(String[] args) throws Exception {
        
        // Creacion de objetos de los diferentes tipos de animales creados
        var eagle = new Eagle("Maria", 2, "hembra", "Arpia");
        var lion = new Lion("Mufasa", 5, "macho", "Naranja");
        var fish = new Fish("Dory", 7, "hembra", "Azul", true);
        var duck = new Duck("Donald", 20, "Macho", "Blanco");

        // Funcuionalidad para el objeto de tipo Aguila
        System.out.println(" ------------------ Aguila ---------------------");
        eagle.fly();
        eagle.hunt();
        eagle.happyBirthday();
        System.out.printf("El aguila tiene %d Años.", eagle.getAge());
        System.out.println("El aguila " + (eagle.canPutEggs() ? "Si" : "No") + " puede poner huevos.");

        // Funcionalidad para el objeto de tipo leon
        System.out.println(" ------------------ Leon ---------------------");
        lion.hunt();
        lion.happyBirthday();
        lion.run();
        lion.roar();
        System.out.printf("El leon se llama %s %n", lion.getName());

        // Funcionalidad para el objeto de tipo Pez
        System.out.println(" ------------------ PEZ ---------------------");
        fish.hunt();
        fish.happyBirthday();
        fish.swin();
        System.out.printf("El pez tiene %d años", fish.getAge());
        System.out.println(fish.getName() + " " + (fish.canPutEggs() ? "Si" : "No") + " puede poner huevos.");
        System.out.println(fish.getName() + " " + (fish.isFromSea() ? "es de mar" : "es de rio"));

        // Funcionalidad para el objeto de tipo leon
        System.out.println(" ------------------ Pato ---------------------");
        duck.hunt();
        duck.happyBirthday();
        duck.makeNoise();
        duck.swin();
        duck.run();
        System.out.printf("El pato se llama %s %n", duck.getName());
        System.out.println(duck.getName() + " " + (duck.canPutEggs() ? "Si" : "No") + " puede poner huevos.");
        
    }
}
