package revise;

class compressstring1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s ="aaabbcccdd";
		int count = 1;
		String out = "";
		
	    for (int i = 1; i < s.length()-1; i++) {
	        if (s.charAt(i) == s.charAt(i + 1)) {
	            count++;
	        } else {
	        	out=out+count+""+s.charAt(i)+"&"+ " ";
	        	
	            	            count =1;
	}
	    }
	        System.out.print(out);
	        System.out.println(count +""+s.charAt(s.length()-1)+"&");

	    }
	
	}


