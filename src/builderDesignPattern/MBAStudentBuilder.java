package builderDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class MBAStudentBuilder extends StudentBuilder{


    @Override
    StudentBuilder setSubject() {
        List<String> temp = new ArrayList<>();
        temp.add("BusinessStudies");
        temp.add("Management");
        subject = temp;
        return this;
    }

    @Override
    public StudentBuilder setStudentType(){
        studentType = "MBA";
        return this;
    }
}
