class Student{
    String name;
}
class varsity{
    void AdmitStudent(Student std_ref){
        std_ref.name="XX";
    }
}

public class referencePassCheck {
    public static void main(String[] args){
        Student std_1= new Student();
        std_1.name="UG";
        System.out.println("Student name: "+ std_1.name);

        varsity sust =new varsity();
        sust.AdmitStudent(std_1);
        System.out.println("Student Admitted: "+ std_1.name);


    }
}
