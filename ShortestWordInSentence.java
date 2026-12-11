package LogicalProgram;

import java.util.Scanner;

public class ShortestWordInSentence {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		
		if(str.trim().isEmpty()) {
			System.out.println("Invalid input");
			sc.close();
			return;
		}

		String words[]=str.trim().split("\\s+");		
		String shortest=words[0];
		for(int i=1;i<words.length;i++) 
		{
			if(words[i].length()<shortest.length()) {
				shortest=words[i];
			}
			
		}
		System.out.println("Shortest word " + shortest  );
	}

}
