package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		/* complete */
		new B(b, "");
	}

	public void printA2() {
		/* complete */ 
		java.io.PrintStream originalOut = System.out;
		java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
		System.setOut(new java.io.PrintStream(out));
		this.b.methodA();
		System.setOut(originalOut);

		try {
			java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.StringReader(out.toString()));
			reader.readLine();
			System.out.println(reader.readLine());
			reader.close();
		}
			
		catch (java.io.IOException e) { 			
		}

	}

	public static void printA3(A a) {
		/* complete */
		a.b.methodB(a.b);
	}
	
}
