class Animal 
{
    int l;
    String canva;
    Animal(int l,String canva)
    {
        this.l=l;
        this.canva=canva;
    }
    void displayAnimal()
    {
        System.out.println("NUmberof Legs: "+l);
        System.out.println("Canva: "+canva);
    }
}
class Mammal extends Animal
{
    String species;
    String food;
    String habitat;

    Mammal(int l,String canva,String species,String food,String habitat)
    {
        super(l,canva);
        this.species=species;
        this.food=food;
        this.habitat=habitat;
    }
    void displayMammal()
    {
        displayAnimal();
        System.out.println("Species "+species);
        System.out.println("Food: "+food);
        System.out.println("Hbaitat: "+habitat);
    }
}
class Dog extends Mammal{
    String name;
    String breed;
    String colour;
     Dog(int l,String canva,String species,String food,String habitat,String name,String breed,String colour)
     {
        super(l,canva,species,food,habitat);
        this.name=name;
        this.breed=breed;
        this.colour=colour;
     }
     void displayDog()
     {
        displayMammal();
        System.out.println("Name: "+name);
        System.out.println("Breed: "+breed);
        System.out.println("Colour: "+colour);
     }
     public static void main(String[] args) {
         Dog d=new Dog(4,"animal","canis","non-veg","Domestic","tommy","labrador","sandal");
        d.displayDog();
     }
}
