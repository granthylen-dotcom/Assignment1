package src;

public class Assigment1 {
	public static int subSequence(String text1, String text2) {
		int counter = 0;
		String [] word1 = new String[text1.length()];
		String [] word2 = new String[text2.length()];
		for(int a = 0; a < word1.length; a++) {
			word1[a] = text1.substring(a, a+1);
		}
		for(int b = 0; b < word2.length;b++) {
			word2[b] = text2.substring(b,b+1);
		}
		int count = 0;
		for(int i = 0; i < text1.length(); i++) {
			for(int j = count; j < text2.length(); j++) {
				if(word1[i].contains(word2[j])) {
					counter++;
					count = j;
					break;
				}
			}
		}
		return counter;
		
	}
	public static void notFibanacci(int n) {
		long [] sequnce = new long [n];
		sequnce[0] = 0;
		sequnce[1] = 2;
		for(int i = 2; i < sequnce.length; i++) {
			sequnce[i] = (long)(1.5 * sequnce[i-1]) + (2 * sequnce[i-2]);
			
		}
		for(int i = 0; i < sequnce.length; i++) {
			System.out.print(sequnce[i] + " ");
		}
		
	}
	public static long whereInSequcne(long n) {
		System.out.println(" ");
		long index = 0;
		long diff1 = 0;
		long diff2 = 0;
		long [] sequnce = new long [20];
		sequnce[0] = 0;
		sequnce[1] = 2;
		for(int i = 2; i < sequnce.length; i++) {
			sequnce[i] = (long)(1.5 * sequnce[i-1]) + (2 * sequnce[i-2]);	
		}
		for(int i = 0; i < sequnce.length; i++) {
			if(sequnce[i] == n) {
				index = i;
				return index;
			}
			else if(sequnce[i] > n) {
				index = i - 1;
				return index; 
			}
		}
		return index;
	}
	public static int removeElements(double [] nums, double val) {
		int counter = 0;
		for(int i = 0; i < nums.length; i++) {
			if(nums[i] < val) {
				nums[i] = 0.0;
			}
			else {
				counter++;
			}
		}
		return counter;
	}
	public static void main(String[] args) {
		double [] nums = {1.1,2.5,4.7,8.1,9.5,10.1}; 
		System.out.println(subSequence("alucards","alliances"));
		notFibanacci(10);
		System.out.println(whereInSequcne(1763));
		System.out.println(removeElements(nums, 8.5));
		
	}
	
	
	
}
