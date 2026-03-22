package factoryDesignPattern.factory;

import factoryDesignPattern.factorrImpl.Circle;
import factoryDesignPattern.factorrImpl.Rectangle;
import factoryDesignPattern.factorrImpl.Shape;
import factoryDesignPattern.factorrImpl.Square;

public class ObjectFactory implements ShapeFactory{

    Shape shapeObj;

    @Override
    public Shape getShapeObject(String shape){
         switch (shape) {
             case "Circle":
                 shapeObj = new Circle();
                 break;
             case "Square":
                 shapeObj = new Square();
                 break;
             default:
                 shapeObj = new Rectangle();
         }
        return shapeObj;
    }

}
