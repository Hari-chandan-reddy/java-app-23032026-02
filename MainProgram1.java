package com.codegnan.javaapp0223032026.program;

import com.codegnan.javaapp0223032026.operation.TokenGenerator;
import com.codegnan.javaapp0223032026.thread.TokenGeneratorThread;

public class MainProgram1 {
	public static void main(String[] args) throws InterruptedException {
		TokenGenerator tokenGenerator = new TokenGenerator();
		
		TokenGeneratorThread tokenGeneratorThread1 = new TokenGeneratorThread(tokenGenerator);
		TokenGeneratorThread tokenGeneratorThread2 = new TokenGeneratorThread(tokenGenerator);
		TokenGeneratorThread tokenGeneratorThread3 = new TokenGeneratorThread(tokenGenerator);
		
		tokenGeneratorThread1.start();
		tokenGeneratorThread2.start();
		tokenGeneratorThread3.start();
	}
}