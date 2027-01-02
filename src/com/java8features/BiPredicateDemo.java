package com.java8features;

import java.util.function.BiConsumer;
import java.util.function.BiFunction; 
import java.util.function.BiPredicate;
import java.util.function.IntPredicate;

public class BiPredicateDemo {

	public static void main(String[] args) {
		BiPredicate<Integer, Integer> bp = (i, i1) -> i * i1 % 2 == 0;
		System.out.println(bp.test(3, 4));
		System.out.println(bp.test(5, 9));
		BiPredicate<String, String> bp1 = (fn, ln) -> fn.length() + ln.length() >= 15;
		System.out.println(bp1.test("Dinesh", "Mittapelli"));
		System.out.println("*********------------***********============************");
		BiFunction<Integer, Integer, Integer> bf=(i,i1)->i*i1;
		System.out.println(bf.apply(5,8));
		
		BiFunction<String, String, String> bf1=(s,s1)->s.toUpperCase().concat(s1.toUpperCase());
		System.out.println(bf1.apply("Dinesh","Mittapelli"));
		System.out.println("*********------------***********============************");
       BiConsumer<Integer, Integer> bc=(a,b)->{
    	   int product=a*b;
    	   System.out.println(product);
       };
       bc.accept(10, 1000);
       IntPredicate i=(i1)->i1*i1%2==0;
       System.out.println(i.test(10));
	}

}
