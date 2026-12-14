public class Main {
    static void main(String[] args) {
        Bird owl = new Bird();

        Zoo moscowZoo = new Zoo();
        moscowZoo.addAnimal(owl);
        moscowZoo.showMove();
        moscowZoo.showSound();

        Elephant elephant = new Elephant();
        moscowZoo.setAnimal(elephant);
        moscowZoo.showMove();
        moscowZoo.showSound();







    }


}
