import java.util.Scanner;
public class RectangleInfo
{
    public static void main(String[] args)
    {
        //variables
        Scanner in = new Scanner(System.in);
        double l;
        double w;

    //process 1 - Gets user input for length and validates it
        do
        {
            System.out.println("Enter the rectangle length: ");
            if (in.hasNextDouble())
            {
                l = in.nextDouble();
                break;
            }
            else
            {
                System.out.println("Please enter only numbers");
            }
        } while (true);

    //process 2 - Gets user input for width and validates it
        do
        {
            System.out.println("Enter the width of the rectangle: ");
            if (in.hasNextDouble())
            {
                w = in.nextDouble();
                break;
            }
            else
            {
                System.out.println("Please only enter numbers.");
            }
        } while (true);

    //process 3 - performs calculations and outputs
        System.out.println("The total area of the rectangle is " + (w * l));
        System.out.println("The perimeter of the rectangle is " + ((w * 2 ) + ( l * 2 )));
        System.out.println("The length of the diagonal is " + Math.sqrt (Math.pow(l, 2) + Math.pow(w, 2)));
    }
}