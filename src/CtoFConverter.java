import java.util.Scanner;
public class CtoFConverter
{
    public static void main(String[] args)
    {
        //variables
        Scanner in = new Scanner(System.in);
        int celsius;
        int fahrenheit;

    //process 1 - Gets user input
        while (true)
        {
            System.out.println("Enter temperature in Celius. (intager only): ");
            if (in.hasNextInt())
            {
                celsius = in.nextInt();
                break;
            }
        //process 1 error - input error. loops back to process 1
            else
            {
                System.out.println("Invalid input. Please enter an integer.");
                in.next();
            }
        }

    //process 2 - performs calculation & output
        {
            fahrenheit = (celsius * 9 / 5 + 32);
            System.out.println("Fahrenheit Temperature: " + fahrenheit + "F");
        }
    }
}