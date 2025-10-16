//ascii 0=48;A=65; a = 97  
//1 byte = 8 bits 
//arrays methods property
//fixed size container 
//holds multiple values of the same data types
//arrays.length  arrays.sort(arr)  arrays.equals(arr1,arr2)  arrays.tostring(arr) arrays.binarysearch(arr,20)  arrays.copyof(arr,n)
import java.util.Arrays;
import java.util.Scanner;

//public class arrays {
//    public static void main(String[] args) {
       /* int[] arr = {30, 10, 20, 50, 40};

        Arrays.sort(arr);  // sorting
        System.out.println("Sorted: " + Arrays.toString(arr));

        int index = Arrays.binarySearch(arr, 20);  // search
        System.out.println("Index of 20: " + index);

        int[] copy = Arrays.copyOf(arr, 3);  // copy
        System.out.println("First 3 elements: " + Arrays.toString(copy));

        Arrays.fill(copy, 99);  // fill
        System.out.println("Filled copy: " + Arrays.toString(copy));
    }
}*/
    	
    	
    	
    	/*int  a = 6;
    	int fact =1;
    			for(int i =1;i<=a; i++) {
    				fact*=i;
    				System.out.println(fact);
    			}
    				
    			}
}*/
    /*	int a =6;
    	int b= 0;
    	int c = 1;
    	for(int i =0;i<=a;i++) {
    		System.out.println(b);
    		int temp = b+c;
    		b= c;
    		c = temp;
    		
    		
    	}
    }}*/
    	
    	/*String s = "mada";
    	String r ="";
    	for(int i=s.length()-1;i>=0;i--) {
    		r = r+ s.charAt(i);
    		
    		
    	}
    	if(s.equals(r)) {
    		System.out.println("euals");
    	}
    	else {
    		System.out.println("not");
    	}
    }
}*/
    	
    	//int n =3;
    	/*Scanner sc = new Scanner(System.in);
    	System.out.println("enter the array");
    	int a = sc.nextInt();
    	int num =1;
    	
    	for(int i =0;i<=a;i++) {
    		for(int j=0; j<=i;j++) {
    			System.out.print( num+ "  ");
    			num++;
    		}
    		
    		System.out.println();
    	}
    }
}*/
    	
    	
    	
    	
    	/*int a[] = {1,2,3,4,5};
    	int max = a[0];
    	int min = a[0];
    	for(int i =0; i<a.length;i++) {
    		if(a[i]>max) {
    			max= a[i];
    			
    		}
    		if(a[i] < min ) {
    			min = a[i];
    			
    		}
    	}
    			System.out.println(max);
    			System.out.println(min);
    		}
    	}
*/
    	
    	
    	/*int n = 4;
    	for(int i = 0;i<=n;i++) {
    		for(int j = 0;j<=i;j++) {
    			System.out.print(j+"");
    			
    			
    		}
    		System.out.println();
    	}
    	for(int i=n;i>=0;i--) {
    		for(int j=i;j>=0;j--) {
    			System.out.print("*");
    		}
    		System.out.println();
    	}
    }
}*/


/*class f {
	void b() {
		System.out.println("to");
	}
}
class g extends f{
	void d() {
		System.out.println("in");
	}
}

    	

public class arrays {
    public static void main(String[] args) {
    	g e = new g();
    	e.b();
    	e.d();
    }
}*/


/*class ani{
	void eat() {
		System.out.println("eating");
		
	}
}
class dog extends ani{
	void barking() {
		System.out.println("barkng");
	}
}
class cow extends dog{
	void meow() {
		System.out.println("meow");
	}
}
public class arrays {
    public static void main(String[] args) {
    	cow e = new cow();
    	e.meow();
    	e.barking();
    	e.eat() ;  
    
    }
    	
    }*/

/*class animal1{
	void eat() {
		System.out.println("eating");
	}
}
class dog extends animal1{
	void bow() {
		System.out.println("bow");
	}
}
class  cat extends animal1{
	void meow() {
		System.out.println("meow");
	}
}


public class arrays {
    public static void main(String[] args) {
    	cat  a = new cat();
    	a.eat();
    	
    	a.meow();
    	dog d = new dog();
    	d.eat();
    	d.bow();
    	
    }}*/


//interface only method their is no body
//implements uses 
//public use
//Interface lo logic ledu, only method names
//



/*interface g{
	void b();
	
}
interface v {
	void c();
}
class d implements g,v {
	public void b() {
		System.out.println("b");
	}
	public void c()
	{
		System.out.println("c");
	}
}




public class arrays {
    public static void main(String[] args) {
    	d z = new d();
    	z.b();
    	z.c();
    }
    	
    }*/

//Base class
/*class A {
 void showA() {
     System.out.println("Class A method");
 }
}

//Derived class from A
class B extends A {
 void showB() {
     System.out.println("Class B method");
 }
}

//Interface with abstract method
interface X {
 void showX();
}

//Class C extends B and implements interface X
class C extends B implements X {
 public void showX() {
     System.out.println("Interface X method");
 }

 void showC() {
     System.out.println("Class C method");
 }
}

//Main class
public class arrays {
 public static void main(String[] args) {
     C obj = new C();
     obj.showA(); // from class A
     obj.showB(); // from class B
     obj.showX(); // from interface X
     obj.showC(); // own method
 }
}*/


//overloading 
//same method name different parameter

/*class cal{
	int add(int a,int b) {
		return a+b;
		
	}
	double add(double a,double b,double c) {
		return a+b+c;
	}
	
}
public class arrays {
    public static void main(String[] args) {
    	cal c = new cal();
    	int a =c.add(3,6);
    	double b = c.add(6.8, 7.8, 9.0);
    	System.out.println(a);
    	System.out.println(b);
    }
    }*/



//Child class lo, parent class method ni same name, same parameters tho redefine cheyyadam.

/*class z {
	void b() {
		System.out.println("b");
	}
	
}
class t extends z{
	void b() {
		System.out.println("c");
	}
}

public class arrays {
    public static void main(String[] args) {
    	z e = new t();
    	e.b();
    }
    }*/


//abstraction 
//hiding internal informatio and showing neccessary information
//Abstraction means:
//Only essential details ni chupinchadam, unnecessary logic ni hide cheyyadam.
//🧠 Telugu-style analogy:
//TV remote lo volume up button untadi.
//You press it → volume increases.
//But internal circuit yela panichestundi teliyadu.
//That’s abstraction

//abstract method with no body
//concrete method with body
//extends uses
//abstract class name = base class onlyy



/*abstract class g{
    abstract  void b();
	void c() {
		System.out.println("c");
	}
}
class d extends g{
	void b() {
		System.out.println("B");
	}
}

public class arrays {
    public static void main(String[] args) {
    	g z = new d();
    	z.b();
    	z.c();
    }}*/



//Encapsulation means:
//Oka class lo data (variables) and methods ni bundle cheyyadam and data ni protect cheyyadam using access control.
//🧠 Telugu-style analogy:
//Oka medicine capsule lo powder undi —
//You can’t see or touch the powder directly, but you can use the capsule safely.


/*class s{
	int age;
	public int getAge() {
		return age;
		
	}
	public void setAge(int age) {
		 age = age;
	}
}
public class arrays {
    public static void main(String[] args) {
    	s  e = new  s();
    	e.setAge(21);
    	System.out.println(e.getAge());
    }}*/




/*public class arrays {
    public static void main(String[] args) {

    	int rows = 4;
        int cols = 5;

        for (int i = 0; i < rows; i++) {           // loop for rows
            for (int j = 0; j < cols; j++) {       // loop for columns
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    System.out.print("*");         // border stars
                } else {
                    System.out.print(" ");         // inner space
                }
            }
            System.out.println();                  // move to next line
        }
    }
}*/



//prime
/*public class arrays {
    public static void main(String[] args) {

    int n =4;
    int count = 0;
    for(int i=1;i<n;i++) {
    	if(n%i==0) {
    		count ++;
    		
    	}
    }
    if(count==1) {
    	System.out.println("p");}
    	else
    	{
    		System.out.println("n");
    	}
    }
    }*/


/*public class arrays {
    public static void main(String[] args) {
        for (int n = 1; n < 15; n++) {
            int count = 0;

            for (int i = 1; i < n; i++) {
                if (n % i == 0) {
                    count++;
                }
            }

            if (count == 1) {
                System.out.println(n + " is Prime");
            }
        }
    }
}*/

public class arrays {
    public static void main(String[] args) {
    	int n= 10;
    	int a =0;
    	int b = 1;
    	for(int i =0;i<10;i++) {
    		System.out.println(a + " ");
    		int temp = a+b;
    		a=b;
    		b = temp;
    	}
    	}
    }













    	

    	
    	