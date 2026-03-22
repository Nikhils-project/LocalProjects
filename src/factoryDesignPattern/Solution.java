package factoryDesignPattern;

import factoryDesignPattern.factorrImpl.Shape;
import factoryDesignPattern.factory.ObjectFactory;

public class Solution {

    public static void main(String[] args){

        ObjectFactory obj =  new ObjectFactory();
        Shape shape = obj.getShapeObject("Square");
        System.out.println(shape.getObject());

    }

}
