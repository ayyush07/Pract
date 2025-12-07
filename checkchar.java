import java.util.Scanner;
class CheckChar
{
public static void main (String [] args)
{
Scanner sc = new Scanner(System.in);
System.out.print("Enter a Character : ");
char ch = sc.next().charAt(0);


if (ch >= 65 && ch <= 90){
System.out.println(ch+ "Its a Upper Case. ");
}

if (ch >= 97 && ch <nx= 122){
System.out.println(ch+ "Its a Lower Case. ");
}

if (ch>=48 && ch<=57){
System.out.println(ch+ "Its a Number. ");
}

if (!(ch >= 65 && ch <= 90)||
   (ch >= 97 && ch <= 122)||
   (ch>=48 && ch<=57)){
System.out.println(ch+ "Its a Special Character. ");
}

sc.close();
}
}