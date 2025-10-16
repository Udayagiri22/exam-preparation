package revise;

class stringcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="aaabbcccd";
		int count = 1;
		String out = "";
		
	    for (int i = 0; i < s.length()-1; i++) {
	        if (s.charAt(i) == s.charAt(i + 1)) {
	            count++;
	        } else {
	        	out=out+s.charAt(i)+""+count + " ";
	        	
	            	            count =1;
	}
	    }
	        System.out.print(out);
	        System.out.println(s.charAt(s.length()-1) +""+count);

	    }
	
	}
	


	
