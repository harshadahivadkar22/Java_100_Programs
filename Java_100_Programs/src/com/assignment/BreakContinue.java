package com.assignment;

public class BreakContinue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int i = 0;

	        while(i < 10) {
	            i++;

	            if(i == 5)
	                continue;

	            if(i == 8)
	                break;

	            System.out.println(i);
	        }

	}

}
