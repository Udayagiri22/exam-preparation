package revise;

class star {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][] = {{1,2,3},
				{4,5,6},
				{7,8,9}};
		int n =3;
		System.out.println("enter the 3*3 matrix");
	
			for(int i = 0;i<n;i++) {
				for(int j = 0;j<n;j++) {
					 if(i%2 == j%2) {
					//	if(a[i][j]%2==0) {
						System.out.print(" * ");
					}
						else {
							System.out.print(a[i][j]+ " ");
						}
					}
				System.out.println("" );
				}
		}
		
	
		}

	


