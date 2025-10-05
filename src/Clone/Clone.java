package Clone;

class Passport implements  Cloneable{
    String passportNumber ;
    Passport(String passportNumber){
        this.passportNumber = passportNumber ;
    }
    protected  Object clone() throws CloneNotSupportedException{
        return super.clone() ;
    }
}

class Student implements Cloneable{
    String name ;
    Passport passport ;
    Student(String name , Passport passport){
        this.name = name ;
        this.passport = passport ;
    }
    protected Object clone() throws CloneNotSupportedException{
        Student student = (Student) super.clone() ;
        student.passport = (Passport) passport.clone() ;
        return student ;
    }
}

public class Clone {
    public static void main(String[] args) throws CloneNotSupportedException{
        System.out.println("This is the clone thing");
        Passport passport = new Passport("1241312341") ;
        Student student = new Student("Mike" , passport) ;
        Student clonedStudent = (Student) student.clone() ;
        clonedStudent.passport.passportNumber = "124" ;
        clonedStudent.name = "Michael" ;
        System.out.println(student.name);
        System.out.println(student.passport.passportNumber);
        System.out.println(clonedStudent.name);
        System.out.println(clonedStudent.passport.passportNumber);
    }
}

// Shallow cloning: Copies objects fields directly, but if a field is a reference to another object, only the reference is copied


