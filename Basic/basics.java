import java.util.Scanner;

public class basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter your Name");
		String Name = scan.nextLine();
		System.out.print("Enter your age");
		int age = scan.nextInt();
		System.out.print("Enter your gender (M/F): ");
		char gender = scan.next().charAt(0);
        System.out.print("Contact Number");
        double Phone = scan.nextInt();
        System.out.println("------------------------------");
        System.out.println("User Details :");
        System.out.println("Your Name      :"+ Name);
		System.out.println("Your age       :"+age);
		System.out.println("Your gender is :"+gender);
		System.out.println("Your phone     :"+Phone);

	}

}
