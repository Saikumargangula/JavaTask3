import java.util.*;
public class buzznum{
 public static void main(String [] args)
 {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number : ");
    int n=sc.nextInt();
    if(n%7==0 || n%10==7)
    {
        System.out.print("NUmber is a buzz number");
    }
    else
      {
        System.out.print("NUmber is not a buzz number");
      }
 }
}