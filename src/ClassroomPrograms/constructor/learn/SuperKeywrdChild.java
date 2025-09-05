package ClassroomPrograms.constructor.learn;

public class SuperKeywrdChild extends SuperKeywrdParent{

    String breed;
    SuperKeywrdChild(String breed,String animalType)
    {
        super(animalType);
        this.breed=breed;

    }
void display()
{
    System.out.println("Type :" +animalType);
    System.out.println("Breed : " +breed);

}
public static void main(String[] args) {
    SuperKeywrdChild usingsuper=new SuperKeywrdChild("dog","shitzu");
    usingsuper.display();
    }

}
