import java.util.*;

public class calculator
{
    public static void main(String args[]){
    int num1;
    int num2;
    Scanner cal=new Scanner (System.in);
    System.out.println("please enter number 1");
    num1=cal.nextInt();
    
    System.out.println("the number you have entered is" +num1);
    
    System.out.println("please enter number 2");
    
    num2=cal.nextInt();
    System.out.println("the number you have entered is" +num2);
    }
}