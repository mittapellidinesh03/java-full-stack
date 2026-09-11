package com.logicalStatements;

import java.util.Scanner;

public class IfElse {
	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		 System.out.println("enter a number:");
		 int x= sc.nextInt();
		if (x >= 0)
			System.out.println("x is positive");  
		else
		System.out.println("x is negetive");
		if(x%2==0)
			System.out.println("x is even");
		else
			System.out.println("x is odd");
		int a1=145;
		if(a1>100) {
			System.out.println("a1 is greater than 100");
		} else {
			System.out.println("a1 is less than 100");
		}
		int a2=17;
		if(a2>=18) {
			System.out.println("voting needhey driving licence nedhey...");
		} else {
			System.out.println("babu chitti kanna inka yedhagaali ra ");
		}
		int marks=24;
		if(marks>=35){
			System.out.println("pass ayyav babu... edho okka roju collector avthav babu");
		} else {
			System.out.println("chadhuvukondi first chadhuvukodaniki mathramey pampisthunnaru");
		}
		int b=55;
		if(b%5==0) {
			System.out.println("b is Divisible by 5");
		} else {
			System.out.println("b is not Divisible by 5");
		}
		int b1=50070;
		if(b1%10==0) {
			System.out.println("b1 is Divisible by 10");
		} else {
			System.out.println("b1 is not Divisible by 10");
		}
		int examAttendane=70;
		if(examAttendane>=75) {
			System.out.println("Vellu mowa velli exam raayu");
		} else {
			System.out.println("Andharu exam raayachu veedu thappa");
		}
		double orderAmount=1000;
		if(orderAmount>=2000) {
			System.out.println("babu  nee order free delivery ");
		} else {
			System.out.println("2000 above order chey ra appude free delivery ");
		}
		int stock=20;
		if(stock<=15) {
			System.out.println("stock undhi ra nani...");
		} else {
			System.out.println("nuv entha ante antha stock undadhi.. stock 15 hey ikkada");
		}
		int age=20;
		if(age>=21) {
         System.out.println("Super ra bittu come on join the club...");			
		} else {
			System.out.println("Babu pakkakelli aaduko Amma");
		}
		int a3=23;
		int a4=44;
		if(a3>a4) {
			System.out.println(a3+" ey peddadhi");
		} else {
			System.out.println(a4+" ey peddadhi");
		}
		int a5=345;
		int a6=72;
		int a7=345;
		if(a6>a5) {
			System.out.println(a6+" is greater");
		} else if(a5>a7) {
			System.out.println(a5+" is greater");
		} else {
			System.out.println(a7+" is greater");
		}
		int a=-22;
		if(a>0) {
			System.out.println(a+":positive");
		} else if(a<0) {
			System.out.println(a+":negetive");
		}else {
			System.out.println(a+":zero");
		}
		int a8=2550;
		
		if(a8%5==0 && a8%2==0) {
			System.out.println(a8+" is even and divisible by 5");
		}
		int a9=78;
		if(a9%5==0 && a9%3==0) {
			System.out.println(a9+" is divisible by 3 and divisible by 5");
		} else {
			System.out.println(a9+" is not  divisible by 3 and divisible by 5");
		}
		int tel=88;
		int eng=95;
		int hin=75;
		int math=39;
		int sci=70;
		if(tel>=35 && hin>=35 && eng>=35 && math >=35 && sci>=35) {
			System.out.println("ALL SUBJECTS ARE PASSED");
		} else {
			System.out.println("All subjects not passed");
		}
		int b2=67;
		if(b2>=70 && b2<=100) {
			System.out.println("GRADE:A");
		} else if(b2>50){
			System.out.println("GRADE:B");
		} else if(b2>=35) {
			System.out.println("GRADE:C");
		} else {
			System.out.println("FAIL");
		}
	int year=364;
	if(year==364) {
		System.out.println(year+" is Leap Year");
	} else {
		System.out.println("Not a Leap year");
	}
    char b3='C';
    if(b3=='a'||b3=='e'||b3=='i'||b3=='o'||b3=='u') {
    	System.out.println(b3+" is vowel");
    }else if(b3=='A'||b3=='E'||b3=='I'||b3=='O'||b3=='U') {
    	System.out.println(b3+" is vowel");
    }else {
    	System.out.println(b3+" is consonant");
    }
    int b4=70;
    if(b4>=60) {
    	System.out.println("senior citizen");
    } else if(b4>=30) {
    	System.out.println("adult");
    } else if(b4>=20) {
    	System.out.println("Young Adult");
    } else if(b4>=11 && b4<=19) {
    	System.out.println("teenager");
    } else {
    	System.out.println("child");
    }
    int sides=3;
    if(sides==3) {
    	System.out.println("Triangle has "+sides+" sides");
    }else {
    	System.out.println("not triangle");
    }
    String pass="Dinnu@123";
    if(pass.length()==9) {
    	System.out.println(pass+" is valid password");
    } else {
    	System.out.println("Invalid password");
    }
    int vayasu=24;
    String qualifiction ="btech";
    int percent=75;
    if(vayasu>=21&&qualifiction=="btech"&&percent>=75)
    	System.out.println("you are eligible for job");
    else
    	System.out.println("not eligible");
    
    
    
		

		

		
		
	}
}
