package com.assignment;

public class CommandLineArgument {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 if(args.length > 0) {
	            System.out.println("Argument: " + args[0]);
	        } else {
	            System.out.println("No command line argument provided.");
	        }

	}

}
