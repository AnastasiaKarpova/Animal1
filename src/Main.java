
public class Main{
    public static void main(String[] args){
        Animal[] animal = new Animal[2];
        animal[0] = new Dog();
        animal[1] = new Cat();

        animal[0].name = "Дик";
        animal[1].name = "Бакс";

        for(int i = 0; i < animal.length; i++){
            animal[i].info();
            animal[i].sound();
        }

    }

}
