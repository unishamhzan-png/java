
import java.util.*;
public class AushadhiPasal
{
    public static void main(String args[]){
    String name;
    String medicinename;
    int price;
    int dose;
    int stock;
    Scanner sc= new Scanner(System.in);
    System.out.println("please enter your name:");
    name=sc.nextLine();
    System.out.println("please enter your desire medicine:");
    medicinename=sc.nextLine();
    System.out.println("please enter your medicine price:");
    price=sc.nextInt();
    System.out.println("please enter your medicine dose:");
    dose=sc.nextInt();
    if (dose>500){
    System.out.println("Cant be prescribe");
    }
    else{
        System.out.println("the prescription is ready");
        System.out.println("full name:"+ name);
        System.out.println("medicine name:"+ medicinename);
        System.out.println("full price:"+price);
        System.out.println("dose:"+ dose);
        
        
    }

    
    }
}