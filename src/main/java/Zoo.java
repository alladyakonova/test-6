public class Zoo {
    private Animal animal;

   public void setAnimal(Animal animal) {
       this.animal = animal;
       System.out.println("Новое животное: " + animal);
   }

    public void addAnimal(Animal animal) {
        this.animal = animal;
        System.out.println("Животное " + animal + " добавлено");
    }

    public void showSound(){
        this.animal.makeSound();
    }

    public void showMove() {
        this.animal.makeMove();

    }




}

