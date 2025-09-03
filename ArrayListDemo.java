package com.collection.List1;


import java.util.ArrayList;
import java.util.Scanner;

//collection can store only objects


public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//          Scanner sc=new Scanner(System.in);
//          int n=sc.nextInt();
          
          ArrayList al=new ArrayList(); //has 3 constructors
          
         
          al.add(10);
          al.add(20);
          al.add(30);
          al.add(40);              //initial capacity of arraylist is 10
          al.
         ArrayList al1=new ArrayList(); //if <Integer> is not given we have to use a Object type to get value we cannot use int
         al1.add(1);
         al1.add(2);
         al1.add(3);
         al1.add(4);
         al1.add(10);
         al1.add(20);//(object)
//         al.add(2,100);    //(position,object)
//         al1.addAll(1,al); //(position,collection)
//       al1.addAll(al); //(collection)  will add the collection after the end of al1.  
         al1.retainAll(al);//will retain only the common elements of al1 and al.
         
         
//          for(Object x:al1) {
//        	  System.out.println(x);//since <Integer> is not given we have to give object type to the reference variable to print the value
//          }
          al.removeAll(al1);//will remove the common elements of al and al1.
          
          
          al.remove(1);//removes element at the given index as parameter.
          
          for(Object x:al) {
        	  System.out.println("PRINTING AL ELEMENTS");
        	  System.out.println(x);//since <Integer> is not given we have to give object type to the reference variable to print the value
          }
          al1.set(1, 10);//it will remove the value present in the given index and replace the specified value (index,object);
          
          System.out.println("The size of al1 is: "+al1.size());//to get size
          
          System.out.println("PRINTING AL1 ELEMENTS");
          for(int i=0;i<al1.size();i++) {
        	  System.out.println(al1.get(i));
          }
          
          al.clear();//this method is used to delete all the values from arraylist
          
          if(al.isEmpty()) { //used to check whether a arraylist is empty returns a boolean value{
        	  System.out.println("AL is empty");
          }
	      ArrayList al2=new ArrayList();
//	      System.out.println("The initial capacity of al2 is:"+al2.size());
	      al2.add(100);
	      al2.add(200);
	      al2.add(300);
	      al2.add(400);
	      al2.add(500);
	      al2.add(100);
	      al2.add(200);
	      al2.add(300);
	      al2.add(400);
	      al2.add(500);
	      al2.add(600);
//	      System.out.println("The initial capacity of al2 is:"+al2.size());
//	      al2.trimToSize();
//	      System.out.println("The modified capacity of al2 is:"+al2.size());
	      if(al2.contains(300)) { //containsAll(collection) used to check whether a collection is present.
	    	  System.out.println("Contains the given value");
	      }
	      
	}

}

