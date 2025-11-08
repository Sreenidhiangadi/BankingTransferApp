package com.app.process;

public sealed class shape permits circle {
    public static void shape1()
    {
    	System.out.println("heyy");
    }
	public static void main(String[] args) {	
    System.out.println("i am this shape");
    circle.circle1();
	}

}
 final class circle extends shape{

	public static  void circle1(){
	System.out.println("hi i am circle");
	circle c=new circle();
	c.shape1();
	}

}

