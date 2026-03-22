package builderDesignPattern;

import static builderDesignPattern.StudentType.BTech;

class Director {

    Student createStudent(StudentType type){

        Student obj;
        if(type == BTech){
            obj = new BTechStudentBuilder().setStudentType().setRollNumber(1).setMotherName("pramila rai").setSubject().build();
        }else{
            obj = new MBAStudentBuilder().setStudentType().setRollNumber(2).setFatherName("Ajay Kumar rai").setSubject().build();
        }
        return obj;
    }
}
