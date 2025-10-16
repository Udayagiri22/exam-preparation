package revise;

public class pnz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int p =0,n=0,z=0;
		int a[] = {1,-1,0,3,12};
		for(int i =0;i<a.length;i++) {
			System.out.println("array" + a[i]);
		}
		for(int b:a) {
			
			if(b>0) {
				p++;
			}
			else if(b<0) {
				n++;
			}
			else {
				z++;
			}
		}
		System.out.println(p);
		System.out.println(n);
		System.out.println(z);
		
		

	}

}
