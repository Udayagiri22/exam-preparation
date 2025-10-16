package revise;

class missing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	        int[] arr = {1, 2, 4, 6, 3, 7, 8};
	        int n = 8; // Total numbers expected
	        int total = n * (n + 1) / 2;
	        int sum = 0;
	        int missing=0;
	        for (int num : arr) {
	        	sum += num;
	        	missing = total - sum;
	        }
	        System.out.println("Missing number is " + missing);


	}

}
