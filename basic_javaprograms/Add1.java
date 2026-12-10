
package basic_javaprograms;
import java.util.*;

public class Add1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" enter the number a");
        int a = sc.nextInt();
        System.out.println("enter the number b");
        int b=sc.nextInt();
        int sum =a+b;
        System.out.println("the sum of a and b is "+ sum);
    sc.close();
    }
    
}
