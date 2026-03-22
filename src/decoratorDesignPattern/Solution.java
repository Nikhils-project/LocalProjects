package decoratorDesignPattern;

import decoratorDesignPattern.base.*;
import decoratorDesignPattern.toppings.ExtraCheese;
import decoratorDesignPattern.toppings.ExtraChillie;
import decoratorDesignPattern.toppings.ExtraPaneer;

public class Solution {

    public static void main(String[] args){

        Base pizza = new ExtraChillie(new ExtraCheese(new ExtraPaneer(new ExtraCheese(new Magarita()))));

        System.out.println("Magrita Pizza with ExtraCheese ExtraPaneer ExtraCheese and ExtraChillie   " +  pizza.getPrice());
    }

}
