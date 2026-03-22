package builderDesignPattern;

import java.util.List;

public class Student {

    int rollNumber;
    String name;
    int age;
    String fatherName;
    String motherName;
    String studentType;

    List<String> subject;

    Student(StudentBuilder builder){
        rollNumber = builder.rollNumber;
        name = builder.name;
        age = builder.age;
        fatherName = builder.fatherName;
        motherName = builder.motherName;
        studentType = builder.studentType;
    }
}
