package decoratorDesignPattern.toppings;

import decoratorDesignPattern.base.Base;

public class ExtraPaneer implements Toppings {

    Base basePizza;

    public ExtraPaneer(Base base){
        basePizza = base;
    }

    @Override
    public int getPrice() {
        return basePizza.getPrice()+50;
    }
}
