package PracticeJava;


public class Stringreverse {

	public static void main(String[] args) {

		String str = "Hello good morning";
		
		String words[] = str.split(" ");

//		USING STRINGBUILDER
 
		StringBuilder result = new StringBuilder();
		
		for(String word : words)
		{
			StringBuilder sb = new StringBuilder(word);
			
			result.append(sb.reverse().toString()).append(" ");
		}
		
		System.out.println(str);
		System.out.println(result);
	

// WITHOUT USING STRINGBUILDER AND WITH LOOPING CONCEPT
		String result1 = "";
		
		for(String word : words)
		{
			String revstr = "";
			for(int i=word.length()-1; i>=0; i--)
			{
				revstr = revstr+word.charAt(i);
			}
			
			result1 = result1 + revstr + " ";
		}
		System.out.println(str);
		System.out.println(result1);

//WITHOUT USING STRINGBUILDER AND WITH TWO POINTER CONCEPT
		String result2 = ""; 
		
		for(String word : words)
		{
			char ch[] = word.toCharArray();
			
			int left = 0;
			int right = ch.length-1;
			
			while(left < right)
			{
				char temp = ch[right];
				ch[right] = ch[left];
				ch[left] = temp;
				
				left++;
				right--;
			}
			result2 += String.valueOf(ch) + " ";
		}
		System.out.println(str);
		System.out.println(result2);
	}

}
