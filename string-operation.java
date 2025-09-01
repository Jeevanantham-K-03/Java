public class StringOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Normal String declaration
		String str1 = "Hello ";
		System.out.println(str1);
		
		// By Creating Object  
		String str2 = new String("World! ");
		System.out.println(str2);
		
		String str3 = str1 + str2;
		System.out.println(str3);
		
		// String operation 
		System.out.println(str3.length());
		System.out.println(str3.charAt(11));
		System.out.println(str1.concat(str2));
		System.out.println(str3.substring(0, 5));
		System.out.println(str1.equals(str3));
		System.out.println(str3.contains("Hello "));
		System.out.println(str3.toLowerCase());
		System.out.println(str3.toUpperCase());
		System.out.println(str3.trim());

	}

}
