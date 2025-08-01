package javaprj.studentmanagement;

public class PolyDemo {
	
	void f1(int a,int b) 
	{
		System.out.println(a+b);
	}
	void f1(int a,int b,int c)
	{
		System.out.println(a+b+c);
	}
	void f1(int x,double y)
	{
		System.out.println(x+y);
	}

	public static void main(String[] args) {
		PolyDemo p =new PolyDemo();
		p.f1(10, 56);
		p.f1(10, 200);
		p.f1(10, 20, 30);
	}

}
