package factoryDesignPattern.factory;

import factoryDesignPattern.factorrImpl.Shape;

public interface ShapeFactory {

    Shape getShapeObject(String shape);
}
