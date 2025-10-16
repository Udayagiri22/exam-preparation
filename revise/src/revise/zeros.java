package revise;

public class zeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {0,1,0,3,2};
		int index = 0;
		for(int i =0; i<a.length;i++) {
			if(a[i]!=0) {
				int temp = a[i];
				a[i] = a[index];
				a[index] = temp;
				index++;
	
			}
		}
		for(int a1:a) {
			System.out.print(a1+ " ");
		}
				
		
		
		

		/*int nums[] = {0,0,0,3,12};
		int index = 0;
		for(int i = 0; i<nums.length;i++){
			if (nums[i] != 0) {
				int temp = nums[i];
				nums[i] = nums[index];
				nums[index] = temp;
				index++;
			}
			
		}
		for (int num : nums) {
		System.out.print(num + " " );
		
 
	}*/

	}

}
