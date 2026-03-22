package builderDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class BTechStudentBuilder extends StudentBuilder {
    @Override
    StudentBuilder setSubject() {
        List<String> temp =  new ArrayList<>();
        temp.add("DSA");
        temp.add("ComputerArchitecture");
        temp.add("SystemDesign");
        subject = temp;
        return this;
    }

    @Override
    public StudentBuilder setStudentType(){
        studentType = "BTech";
        return this;
    }
}
