package string1;

public class s1 {

	public static void main(String args[])		{
			String s = "Welcome";
			StringBuffer a = new StringBuffer("Hello World");
			StringBuilder b = new StringBuilder("Test data");
			System.out.println(s+a+b);
			a.append(b);
			System.out.println(a+b);
	}
	
}
