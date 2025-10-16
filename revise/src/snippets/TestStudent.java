package snippets;
class Student { 

   String name; 
//    Student() {
//        name = "Dinesh";  ////
//    }

 Student(String n) { 

        name = n; 

    } 

} 

 

public class TestStudent { 

    public static void main(String[] args) { 

        Student s = new Student("Dinesh");
        

        System.out.println(s.name); 

    } 

} 