/*Exception = unexpected error during program execution
Handling = catching and managing that error without crashing
Oka student exam lo mistake chesadu → teacher handle chesi explain chestundi instead of punishing.
- try → risky code
- catch → error ni handle cheyyadam
- finally → always run block
- throw → manual error throw
- throws → method declaration*/



//to catch errors during program execution without crashing
//try  -- risky code here
//catch ---  try block lo error vaste catch block lo pattukoni proper mssg ni read cheyadam
//throw -- program lo manam custom error create chesi  jvm ki throw cheyadam
//         actual error ni create cheyadam
//throws---  method risky ani declare cheyadam

 //arithmetic null pointer arrayindexoutofbounds number format illegalargument 
/*class exceptions {

	/*public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		int a=5;
		if(a==5) {
			throw new ArithmeticException("manual throw");
		}
		int b = a/0;
		System.out.println(b);
		

	}
		catch(ArithmeticException exception) {
			System.out.println("a" + exception.getMessage());
		} finally {
			System.out.println("finall block");
		}
			
		}

}*/


/*public class exceptions {
    public static void main(String[] args) throws InterruptedException {
        Thread.sleep(1000); // risky method
        System.out.println("Done");
    }
}*/





class MyException extends Exception {
    public MyException(String message) {
        super(message); // pass message to parent class
    }
}
public class exceptions {
    public static void main(String[] args) {
        int age = 15;

        try {
            if (age < 18) {
                throw new MyException("Age must be 18+ for voting");
            } else {
                System.out.println("Eligible for voting");
            }
        } catch (MyException e) {
            System.out.println("Custom Error: " + e.getMessage());
        }
    }
}


    





