package revise;

import java.util.Arrays;
import java.util.Scanner;

class duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	      int[] arr = {1, 6, 3, 3, 4, 4, 5};
		/*Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }*/

	      Arrays.sort(arr);

	        for (int i = 0; i < arr.length; i++) {
	            int count = 0;
	            for (int j = 0; j < arr.length; j++) {
	                if (arr[i] == arr[j]) { 
	                    count++;//1//1
	                }
	            }
	            if (count == 1) {
	                System.out.print(arr[i] + " ");//arr[0]   arr[1] arr[6]
	            }
	        }

	}

}
