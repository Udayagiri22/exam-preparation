package snippets;

class Person { 

    private int age; 

 

    public Person(int age) { 

        this.age = age; 

    } 
    public int getAge() {  ////
    	return age;
    }

} 

 

public class age { 

    public static void main(String[] args) { 

        Person p = new Person(25); 

        System.out.println(p.getAge()); 

    } 

} 
