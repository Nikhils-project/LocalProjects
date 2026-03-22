package builderDesignPattern;

import java.io.PrintStream;

public class Solution {

    public static void main(String[] args){

        Director dirObj = new Director();
        Student obj =  dirObj.createStudent(StudentType.BTech);
        System.out.println(obj.studentType);
        System.out.println(obj.rollNumber);

        obj =  dirObj.createStudent(StudentType.MBA);
        System.out.println(obj.studentType);
        System.out.println(obj.rollNumber);
    }
}
