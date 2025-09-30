import java.sql.SQLOutput;
import java.util.Scanner;
public class HighorLow
{
    public static void main(String[] args)
    {
        //variables
        Scanner in = new Scanner(System.in);
        int randNum = (int)(Math.random() * 10) + 1;
        int userNum;

    //process 1 - gets user input
        do
        {
            System.out.println("Enter your number between 1 - 10: ");
            if(in.hasNextInt())
            {
                userNum = in.nextInt();
                break;
            }
            else
            {
                System.out.println("Enter ONLY a number between 1 - 10.");
            }
        } while (true);
    //process 2 - compares user and random number
        if (userNum == randNum)
        {
            System.out.println("You got it right!");
        }
        else if (userNum > randNum)
        {
            System.out.println("You're too high. The number was " + randNum);
        }
        else if (userNum < randNum)
        {
            System.out.println("You're too low. The number was " + randNum);
        }
        else{}
    }
}