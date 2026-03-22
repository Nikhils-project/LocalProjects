package builderDesignPattern;

import java.util.List;

public abstract class StudentBuilder {

    int rollNumber;
    String name;
    int age;
    String fatherName;
    String motherName;
    List<String> subject;
    String studentType;

    StudentBuilder setRollNumber(int roll){
        rollNumber = roll;
        return this;
    }

    StudentBuilder setName(String name){
        this.name = name;
        return this;
    }

    StudentBuilder setAge(int age){
        this.age = age;
        return this;
    }

    StudentBuilder setFatherName(String fatherName){
        this.fatherName = fatherName;
        return this;
    }

    StudentBuilder setMotherName(String motherName){
        this.motherName = motherName;
        return this;
    }

    Student build(){
        return new Student(this);
    }

    abstract StudentBuilder setSubject();
    abstract StudentBuilder setStudentType();

}
