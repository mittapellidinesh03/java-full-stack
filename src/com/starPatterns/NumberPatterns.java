package com.starPatterns;

public class NumberPatterns {

	public static void main(String[] args) {
  for(int i=1;i<=6;i++) {
	  for(int j=1;j<=i;j++) {
		  System.out.print(j);
	  }
	  System.out.println();
  }
  System.out.println("**************");
  for(int i=1;i<=6;i++) {
	  for(int j=1;j<=i;j++) {
		  System.out.print(" ");
	  }
	  for(int j=6;j>=i;j-- ) {
		  System.out.print(j);
	  }
	  System.out.println();
  }
	}

}
