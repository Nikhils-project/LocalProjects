package decoratorDesignPattern.toppings;

import decoratorDesignPattern.base.Base;

public class ExtraCheese implements Base {

    Base basePizza = null;

    public ExtraCheese(Base base){
        basePizza = base;
    }

    @Override
    public int getPrice() {
        return basePizza.getPrice()+10;
    }
}
