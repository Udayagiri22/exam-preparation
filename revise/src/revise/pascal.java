package revise;

class pascal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =4;
		for(int i =0;i<=n;i++) {
			int v = 1;
			for(int j=0;j<=i;j++) {
				System.out.print(v+" ");
				v=v*(i-j)/(j+1);
			}
			System.out.println();
			
		}

	}

}
