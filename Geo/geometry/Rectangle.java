package geometry;
import java.util.Scanner;

public class Rectangle {
    public double length;
    public double width;

    Scanner sc = new Scanner(System.in);
    public void getInput(){
        
        System.out.println("Enter Length =");
        length=sc.nextInt();

        System.out.println("Enter Width =");
        width=sc.nextInt();
     }
     

    public void displayDetails(){
        double area=length*width;
        double perimeter=2*(length+width);
        System.out.println("Area Of Rectangle = "+area);
        System.out.println("Perimeter of Rectangle = "+ perimeter);
     }
}
