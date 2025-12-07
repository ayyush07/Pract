import java.util.Scanner;
class EvenOdd
{
public static void main (String [] args) 
{
Scanner sc = new Scanner(System.in);
System.out.print ("Enter a Number : ");
int num = sc.nextInt();
num %=2;
System.out.print(num+" : ");
System.out.println(num == 0);
}
}
 