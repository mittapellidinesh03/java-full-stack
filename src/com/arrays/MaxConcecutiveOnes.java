package com.arrays;

public class MaxConcecutiveOnes {

	public static void main(String[] args) {
		int[] arr= {0,0,0,1,1,1,0,0,1,1,1,1,0};
		
		int max=0;
		int[] a=new int[2];
		for(int i=0;i<arr.length;i++) {
			int count=0;
			for(int j=i;j<arr.length;j++) {
				if(arr[i]==arr[j] && arr[i]==1 ) {
					count++;
				} else {
					break;
				}
				if(count>max) {
					max=count;
					a[0]=i;
					a[1]=j;
				}
			}
		}
   System.out.println("max concecutive ones:"+max);
   System.out.println("indexes:"+a[0]+","+a[1]);
	}

}
