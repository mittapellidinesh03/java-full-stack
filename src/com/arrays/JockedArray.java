package com.arrays;

public class JockedArray {

	public static void main(String[] args) {
   int[][] arr=new int[3][];
  arr[0]=new int[3];
  arr[1]=new int[3];
  arr[2]=new int[2];
  
  arr[0][0]=100;
  arr[0][1]=200;
  arr[0][2]=300;
  
  arr[1][0]=400;
  arr[1][1]=500;
  arr[1][2]=600;
  
  arr[2][0]=700;
  arr[2][1]=800;
  for(int ar[]:arr) {
	  for(int a:ar) {
		  System.out.print(a+" ");
	  }
	  System.out.println();
  }
  
   
	}

}
