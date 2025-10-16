import java.util.Scanner;

public class SafeInput
{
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
