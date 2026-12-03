package com.java.learn.dsa.searching;

public class Practice {
	
	public static void main(String [] args) {

	int a[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 };
	int n =a.length;
	int s = 0;
	int find=20;
	
	int ans=getIndex(a,s,n,find);
	
	System.out.println(ans);
	}
	
	static int getIndex(int[] a,int s,int n,int f) {
		
		while(s<n) {
			int mid=(s+n)/2;
			
			if(f==a[mid]) {
				return mid;
			}
			else if(f<mid){
				n=mid-1;
			}else {
				s=mid+1;
			}
		}
		
		return -1;
	}
}
