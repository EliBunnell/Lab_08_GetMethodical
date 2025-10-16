import java.util.Scanner;

public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        //text getNonZeroLengthString
        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name);
        //second test for library
        name = SafeInput.getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name);

    }
    //Method Defs go here!

    /**
     * Get a non-zero length string from the user
     * use: String name = getNonZeroLenString(pipe, prompt);
     * @param pipe the Scanner to use for input
     * @param prompt - prompt for input
     * @return the non-empty string
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do {
            System.out.print(prompt);
            retString = pipe.nextLine();
            if (retString.isEmpty())
            {
                System.out.println("You must enter at least one character. Please try again.");

            }


        }while(retString.isEmpty());

        return retString;
    }





}