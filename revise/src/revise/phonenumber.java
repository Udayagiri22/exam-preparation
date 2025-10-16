package revise;

import java.util.Arrays;

public class phonenumber {
public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {6,2,8,1,0,8,6,8,3,7};
		int sum =0;
		Arrays.sort(a);
		
		System.out.println("enter the sorted elements");
		for(int i=0;i<a.length;i++) {
			System.out.println( a[i]);
		}
		
		System.out.println("enter the even position sum");
		for(int i=0;i<a.length;i+=2) {
			sum+=a[i];
			System.out.println(sum);
			
			
		}

	}

}

