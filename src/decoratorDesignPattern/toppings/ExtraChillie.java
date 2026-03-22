package decoratorDesignPattern.toppings;

import decoratorDesignPattern.base.Base;

public class ExtraChillie implements Base {

    Base basePizza;

    public ExtraChillie(Base obj){
        basePizza = obj;
    }

    @Override
    public int getPrice(){
        return basePizza.getPrice()+20;
    }

}
