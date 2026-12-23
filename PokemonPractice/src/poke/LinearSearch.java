package poke;
import java.io.*;
import java.util.Scanner;

public class LinearSearch {

		public int search(int arr[], int target) {
	        int point = -1;

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == target) {
	                point = i;
	                break;
	            }
	        }

	        return point;
	    }

	    public static void main(String[] args) {
	    	Scanner sc = new Scanner(System.in);

	        int arr[] = {1, 4, 7, 25, 94, 143, 149, 150};

	        LinearSearch LS = new LinearSearch();

	        int target = 94;

	        if (LS.search(arr, target) > -1) {
	            System.out.println("Found! Locate at " + LS.search(arr, target));
	        }
	        else {
	            System.out.println("Not Found!");
	        }
	    }
	}


	
	

