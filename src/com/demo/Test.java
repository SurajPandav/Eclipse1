package com.demo;




public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		B b1=new B();
		A a1=new A();
		
		a1.setObj(b1);
		
//		
		
		b1.setY(98);
		System.out.println(a1.getX());
		System.out.println(a1.getObj());
		System.out.println(a1);
//		
		System.out.println(b1);
		System.out.println(b1.getY());
	}

}
