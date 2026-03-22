package confusion;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Solution {

    public static void main(String[] args){
        Child obj =  new Child(3);
        int[][] arr=obj.generateMatrix(4);
//        for(int s=0;s<4;s++){
//            System.out.println(Arrays.toString(arr[s]));
//        }
    }

    public static ArrayList<Integer> factorial(int n) {
        // code here
        BigInteger fact =new BigInteger("1");;
        for(int i=1;i<=n;i++){
            fact = fact.multiply(new BigInteger(String.valueOf(i)));
        }
        ArrayList<Integer> lst = new ArrayList<>();
        String str = "";
        str.substring(0,0);
        while(fact.intValue()>0){
            BigInteger temp = fact.mod(new BigInteger(String.valueOf(10)));
            lst.add(temp.intValue());
            fact = fact.divide(new BigInteger(String.valueOf(10)));
        }

        Collections.reverse(lst);
        return lst;
    }


}
