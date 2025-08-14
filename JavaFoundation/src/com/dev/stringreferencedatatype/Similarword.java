package com.dev.stringreferencedatatype;

public class Similarword {
	
	public static void main(String[] args) {
		String str="I can can I do this Do do this do do this this";
		
		String[] words=str.split(" ");
		String res="";
		for (String word : words) {
			boolean found=false;
			for( String str1 : res.split(" ")) {
				if(word.equalsIgnoreCase(str1)) {
					found = true;
					break;
				}
				
				
			}
			if(!found) {
				res=res+word+" ";
			}
			
		}
		
		System.out.println(res);
	}

}
