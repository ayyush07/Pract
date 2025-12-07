import java.util.Scanner;
class IncresePay
{
	public static void main(String[] args) 
	{
		System.out.println("Enter a salary : ");
		Scanner sc = new Scanner(System.in);
		double salary = sc.nextDouble();
		
	    System.out.println("Enter a monthly Targeted Score : ");
		int score =sc.nextInt();
		
		if(score > 90 ){
			salary = salary + (salary*0.03);
		}
		else {
			salary = salary + (salary*0.01);
		}
		System.out.println("Final Salary after Incriment : "+salary);
	}
}         