package com.app.process;

import java.util.*;

record account(String name,int accno,int amt) {}
record beneficiary(String name) {
   public void bene(String pname) {
	if(name!=null && name.equals(pname))
		System.out.println("true");
	else
		System.out.println("false");
}
}
public class Paymentops {
    public static void transaction(String name,int id,int amt) {
    	int balance=50000;
    	if(balance<amt)
    	{
    		System.out.println("balance insufficient");
    		
    	}
    	else
    	{
    		System.out.println("before transaction:"+amt);
    		account ac=new account(name,id,balance-amt);
    		System.out.println("after transaction:"+ac.amt());
    	}
    	
    }
    public static int lambdaswitch() {
    	String name="mini";
    	int n=switch(name) {
    	case "sreenidhi"->{
    		System.out.println("this is sreenidhi");
    		yield 100;
    	}
    	case "mini"->500;
    	default ->100;
    	};
    	return n;
    }
	public static void main(String[] args) {
		transaction("nidhi",123,45000);
		beneficiary bf=new beneficiary("sree");
		bf.bene("sree");
		List<account> list = new ArrayList<>();
		System.out.println(lambdaswitch());
//		Scanner sc=new Scanner(System.in);
//		int n=sc.nextInt();
//		for(int i=1;i<=n;i++)
//		{
//			System.out.println("enter name:");
//			String name=sc.next();
//			System.out.println("enter acc no");
//			int acc=sc.nextInt();
//			System.out.println("enter amt");
//			int amt=sc.nextInt();
//			list.add(new account(name,acc,amt));
//			
//		}
//		list.stream()
//	    .sorted(Comparator.comparing(account::amt).reversed())
//	    .forEach(System.out::println);
	}
	

}
