
class a {
	void w () {
		System.out.println("a");
	}
}
class b extends a {
	void z() {
		System.out.println("b");
	}
	
}

class c extends a {
	void q() {
		System.out.println("o");
	}
}

class animal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		c i = new c();
		i.q();
		
		i.w();
		b y = new b();
		y.z();
		y.w();
		
		

	}

}
