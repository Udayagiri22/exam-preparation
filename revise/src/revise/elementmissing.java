package revise;
public class elementmissing {
public static void main(String[] args) {
	        int[] arr = {2, 3, 7, 8, 10};
	        int start = 2;
	        int end = 10;
	        for (int i = start; i <= end; i++) {
	            int count = 0;
 
	            // Count how many times i appears in arr
	            for (int j = 0; j < arr.length; j++) {
	                if (arr[j] == i) {
	                    count++;
	                }
	            }
 
	            // If count is 0, the element is missing
	            if (count == 0) {
	                System.out.print(i + " ");
	            }
	        }
	    }
	}
