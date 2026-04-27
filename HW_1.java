package chapter7;




	/*
	 *  Date :4/23/26
	 *  Programmer: Abdul Mirza
	 */
	

	import java.util.Scanner;

	public class HW_1 {

		public static void main(String[] args) {
			System.out.println("1st problem FInished by Abdul Mirza");
			
			//create a new Scanner
			Scanner input = new Scanner(System.in);
			
			
			
			System.out.print("Enter number of elements: ");
			
			
	        int Enum = input.nextInt();


	        int[] list1 = new int[Enum];
	        int[] list2 = new int[Enum];

	       
	        System.out.println("Enter numbers for list 1");
	        System.out.println("------------------------------- ");
	        for (int i = 0; i < Enum; i++) {
	            System.out.print("Enter number " + (i+1) + ": ");
	            list1[i] = input.nextInt();
	        }

	        System.out.println("");

	        // ---------------- LIST 2 ----------------
	        System.out.println("Enter numbers for list 2");
	        System.out.println("------------------------------- ");
	        for (int e = 0; e < Enum; e++) {
	            System.out.print("Enter number " + (e + 1) + ": ");
	            list2[e] = input.nextInt();
	        }

	        System.out.println("");

	        // Display list 1
	        System.out.println("List 1 -------------------------");
	        displayList(list1);
	        
	        // Display list 2
	        System.out.println("\nList 2 -------------------------");
	        displayList(list2);
			
	        
	       boolean res= compareList(list1 , list2);
	       
	       if(res) {
	    	   System.out.println("\nList 1 and list 2 are identical");
	       }
	       else {
	    	   System.out.println("\nList 1 and list 2 are not identical");
	       }
	     
	     

		}

	
		
	    public static void displayList(int[] array) {
	        for (int i = 0; i < array.length; i++) {
	            System.out.print(""+ array[i] + " ");
	            
	        }
	    }
	    
	    //6) Create a method to compare each number
	    public static boolean compareList(int[] array, int[] array1) {
	    	
	    	for (int i =0 ; i < array.length; i++) {
	    		if (array[i] == array1[i]) {
	    			
	    			
	    			return true;
	    		}
	    	}
	    	
	    	return false;
	    	
	    	
	    }
	}
