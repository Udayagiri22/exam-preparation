package snippets;

public class arithmetic { 

		    public static void main(String[] args) { 

		        try { 

		            int a = 10 / 0; 

		            int[] arr = new int[5]; 

		            arr[10] = 50; 

		        } catch (ArithmeticException e) { 

		            System.out.println("Divide by zero error"); 

	}
		        catch (ArrayIndexOutOfBoundsException e) {
		            System.out.println("Array index out of bounds");
		 
		    } 

		    }
}

