import java.sql.SQLOutput;
import java.util.Scanner;
public class FuelCosts
{
    public static void main(String[] args)
    {
        //variables
        Scanner in = new Scanner(System.in);
        double gallons;
        double mpg;
        double price;

    //process 1 - Gets user input for gallons of gas in tank
        do
        {
            System.out.println("Enter the number of gallons in your tank: ");
            if (in.hasNextDouble())         //validates number input
            {
                gallons = in.nextDouble();
                if (gallons > 0) {          //validates positive input
                    break;
                }
                else
                {
                    System.out.println("Value must be greater than 0.");
                }
            }
            else
            {
                System.out.println("Invalid entry. Value must be a number.");
            }
        } while (true);
    //process 2 - gets user input for miles per gallon
        do
        {
            System.out.println("Enter the number of miles your vehicle can go with 1 gallon of gas: ");
            if (in.hasNextDouble())     //validates number input
            {
                mpg = in.nextDouble();
                if (mpg > 0) {          //validates positive input
                    break;
                }
                else
                {
                    System.out.println("Value must be greater than 0.");
                }
            }
            else
            {
                System.out.println("Invalid entry. Value must be a number.");
            }
        } while (true);

        //process 3 - gets user input for price of gas
        do
        {
            System.out.println("Enter the price of gas: ");
            if (in.hasNextDouble())         //validates number input
            {
                price = in.nextDouble();
                if (price > 0) {          //validates positive input
                    break;
                }
                else
                {
                    System.out.println("Value must be greater than 0.");
                }
            }
            else
            {
                System.out.println("Invalid entry. Value must be a number.");
            }
        } while (true);

        //process 4 - outputs the cost to drive 100 miles
        System.out.println("The cost to drive 100 miles: " + ((100 / mpg) * price));

        //process 5 - outputs the total miles vehicle can go on a full tank of gas
        System.out.println("You can drive " + (gallons * mpg) + " miles with a full tank.");
    }
}