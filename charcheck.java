import java.util.*;
public class charcheck{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the String : ");
        String s=sc.nextLine();
        System.out.print("Enter a character u want to search : ");
        // String input=sc.nextLine();   for capturing space also
        // char ch=input.charAt(0);
        char ch=sc.next().charAt(0);
        int c=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==ch)
            {
                c=1;
                break;
            }
        }
        if(c==1)
            System.out.print("Character is present in the String");
        else
            System.out.print("Character is not present in the String");
    }
}