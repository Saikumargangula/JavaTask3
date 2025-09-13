import java.util.*;

public class anagram{
    public static void main(String[] args)
    {
         Scanner sc=new Scanner(System.in);
         System.out.print("Enter the input String : ");
         String s=sc.nextLine();
         System.out.print("Enter the another String : ");
         String s2=sc.nextLine();
         int c=0;
         if(s.length()==s2.length())
         {
            for(int i=0;i<s.length();i++)
              {
                for(int j=0;j<s.length();j++)
                {
                     if(s.charAt(i)==s2.charAt(j))
                      {
                          c++;
                          break;
                      }                  

                } 
                while(i<s.length()-1 && s.charAt(i)==s.charAt(i+1))
                             i++;
              }
            System.out.println(c);
           if(c==s.length())
                
                 System.out.print("Anagram");
           else
                 System.out.print("Not an Anagram");

        }
         else
         { 
            System.out.print("Not an Anagram");
         }
        
    }
}