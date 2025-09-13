import java.util.*;
public class swaparr{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no.of elements in  both array's : ");
        int n=sc.nextInt();
        int a[]=new int[n];
        int b[]=new int[n];
        System.out.print("enter elements in array a : ");
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        System.out.print("enter elements in array b : ");
        for(int i=0;i<n;i++)
        {
            b[i]=sc.nextInt();
        }
        
        for(int j=0;j<n;j++)
        {
            int temp=a[j];
            a[j]= b[j];
            b[j]=temp;
        }
         System.out.println("After Swaping Arrays");
        System.out.print("elements in array a : ");
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
       System.out.println();
       System.out.print("elements in array b : ");
        for(int i=0;i<n;i++)
        {
            System.out.print(b[i]+" ");
        }
        
    }
}