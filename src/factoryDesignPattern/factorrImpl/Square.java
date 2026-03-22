package factoryDesignPattern.factorrImpl;

public class Square implements Shape {

    @Override
    public int getObject(){
        System.out.println("This is square object");
        return 0;
    }
}
