package com.codegnan.javaapp0223032026.operation;

public class TokenGenerator {
	public int tokenNumber;
	
	public synchronized String generateTokens() {
		String tokens = "";		
		
		//synchronized(this) {
			for (int num = 0; num < 10; num++) {
				tokenNumber++;
			
				tokens += tokenNumber + " ";
			}
		//}
			
		tokens = tokens.trim();
			
		return tokens;
	}
}

/*
public class TokenGenerator {
	public int tokenNumber;
	
	public String generateTokens() {
		String tokens = "";		
		
		for (int num = 0; num < 10; num++) {
			tokenNumber++;
			
			tokens += tokenNumber + " ";
		}
					
		tokens = tokens.trim();
			
		return tokens;
	}
}
*/