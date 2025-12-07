import java.util.Scanner;
class EvenOddLoop{
public static void main (String[]args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a Number : ");
int a = sc.nextInt();

if (a%2==0){
System.out.println ("This is even number ");
}

if (a%2==1){
System.out.println ("This is odd number ");
}
}
}

