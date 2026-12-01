import java.util.Scanner;
public class Student1{
    public static void main (String[]args){
        Scanner input=new Scanner (System.in);
        System.out.print("Enter your name:");
        String name= input.nextLine();
        System.out.print("Enter your addmission number:");
        String admNo= input.nextLine();
        System.out.print("Enter your registered course");
        String course= input.nextLine();
        System.out.println("\n--- Student Details---");
        System.out.println("Name:"+name);
        System.out.println("addmission number:"+admNo);
        System.out.println("course:"+course);

        input.close();
}
}