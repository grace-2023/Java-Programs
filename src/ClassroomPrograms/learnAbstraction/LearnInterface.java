package ClassroomPrograms.learnAbstraction;




public class LearnInterface {
    public static void main(String[] args) {
        Vehicle mycar=new Car();
        mycar.start();
        mycar.stop();

        Vehicle mybike=new Bik();
        mybike.stop();
        mybike.start();
    }
}
