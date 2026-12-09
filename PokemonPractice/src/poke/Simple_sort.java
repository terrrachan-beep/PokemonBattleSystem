package poke;
import java.io.*;
import java.util.*;
public class Simple_sort {

	public Simple_sort() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		int a = 45, b = 59;
//
//		System.out.println(a + "," + b);
//
//		if (a > b) {
//		    int temp = a;
//		    a = b;
//		    b = temp;
//		}
//
//		System.out.println(a + "," + b);
//
//		if (a < b) {
//		    int temp = a;
//		    a = b;
//		    b = temp;
//		}
//
//		System.out.println(a + "," + b);
		
		
		
		//bubble　sort　6まで
//		Scanner sc = new Scanner(System.in);

//		int[] array1 = new int[6];
//		
//		for (int t = 0 ; t<array1.length;t++) {
//			array1[t] = sc.nextInt();
//		}
//		
//		for (int i= 0;i<array1.length;i++) {
//			for (int j=0;j<array1.length-1-i;j++) {
//				
//				if(array1[j]>array1[j+1]) {
//					
//					int temp=array1[j];
//					array1[j]=array1[j+1];
//					array1[j+1]=temp;
//				}
//			}
//		
//			for (int k=0;k<array1.length;k++) {
//				System.out.print(array1[k]+" ");
//			}
//			System.out.println();
//		}
		
		
		
		//bubble　sort　無制限
		Scanner sc = new Scanner(System.in);
		
		int[] array2 = new int[1000];
		int count = 0;
		
		while(true) {
			int num = sc.nextInt();
			if (num == 0) {
				break;
			}
			array2[count] = num;
			count++;
		}
		
		for (int i= 0;i<count-1;i++) {
			for (int j=0;j<count-1-i;j++) {
				
				if(array2[j]>array2[j+1]) {
					
					int temp=array2[j];
					array2[j]=array2[j+1];
					array2[j+1]=temp;
				}
			}
		
			for (int k=0;k<count;k++) {
				System.out.print(array2[k]+" ");
			}
			System.out.println();
		}
				
		
		
		//Selection Sort
//		Scanner sc = new Scanner(System.in);
//
//        int[] array1 = new int[6];
//
//        for (int t = 0; t < array1.length; t++) {
//            array1[t] = sc.nextInt();
//        }
//
//        for (int i = 0; i < array1.length; i++) {
//
//            // find min
//            int minindex = i;
//
//            for (int j = i; j < array1.length; j++) {
//
//                if (array1[j] < array1[minindex]) {
//                    minindex = j;
//                }
//            }
//
//            // Swap
//            if (minindex != i) {
//                int temp = array1[i];
//                array1[i] = array1[minindex];
//                array1[minindex] = temp;
//            }
//            
//            for (int k = 0; k < array1.length; k++) {
//                System.out.print(array1[k] + " ");
//            }
//            
//            System.out.println();
//        }

        
        

        
    

		
		//Exchange Sort
//		Scanner sc = new Scanner(System.in);
//
//		int[] array1 = new int[6];
//		
//		for (int t = 0 ; t<array1.length;t++) {
//			array1[t] = sc.nextInt();
//		}
//		
//		for (int i= 0;i<array1.length;i++) {
//			for (int j=i+1;j<array1.length;j++) {
//				
//				if(array1[i]>array1[j]) {
//					
//					int temp=array1[i];
//					array1[i]=array1[j];
//					array1[j]=temp;
//				}
//			}
//		
//			for (int k=0;k<array1.length;k++) {
//				System.out.print(array1[k]+" ");
//			}
//			System.out.println();
//		}
		
		
	}

}
