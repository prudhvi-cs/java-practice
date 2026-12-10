package basic_javaprograms;

import java.util.*;
public class Pattern{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the n:");
        int n= sc.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=i;j++)
            {

            System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}