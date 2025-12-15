// Get and Print Strng in Double Quotes
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println("Hello \""+str+"\"");
        // System.out.println("Hello \"All\" ");
    }
}