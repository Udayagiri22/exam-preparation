//sequence of character to store as an object in java
//immutable
//methods  length() charAt(i) touppercase to lowercase() trimm() contains()  startswith() endswith() contains ()

import java.util.Scanner;

public class strings {
    public static void main(String[] args) {
       /* String s = "  Java Programming  ";

        System.out.println("Length: " + s.length());
        System.out.println("Trimmed: " + s.trim());
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Contains 'gram': " + s.contains("gram"));
        System.out.println("Replace 'a' with '*': " + s.replace('a', '*'));
        System.out.println("Substring (5, 15): " + s.substring(5, 15));
    }
}*/
    	
    	
    	//String s= "java";



/*Scanner sc = new Scanner(System.in);
String s = sc.nextLine();

    	
    	String r = " ";
    	for(int i = s.length()-1;i>=0;i--) {
    		r =r + s.charAt(i);
    		
    	}
    	System.out.println(r);
    }
}*/
    	
    	Scanner sc = new Scanner(System.in);
    	String s = sc.nextLine();
    	String r = " ";
    	for(int i =s.length()-1; i>=0;i--) {
    		r = r+s.charAt(i);
    		
    	}
        if (s.equals(r)) {
        	System.out.println("e"); }
        else {
        		System.out.println("n");
        	}
        	}
        }
