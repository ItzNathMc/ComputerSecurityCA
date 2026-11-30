import java.io.File;
import java.util.Scanner;
import java.io.IOException;
public class AESEncryption {
    public static void main(String[] args) throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        int choice = 0;

        while (choice <1 || choice > 3)
        {
            menu();
            try{
                choice = keyboard.nextInt();
                if (choice < 1 || choice > 3)
                {
                    System.out.println("PLease enter a valid choice");
                }
            }catch(Exception e)
            {
                System.out.println("Please enter a valid choice !");
                keyboard.nextLine();
            }
        }








        String pattern="^.+\\.txt$";

        File inputFile = new File("evan.txt");
        Scanner input = new Scanner(inputFile);
        while (input.hasNext())
        {
            System.out.print(input.next() + " ");
            System.out.println();
        }
    }

    public static void menu()
    {
        System.out.println("--- Menu ---");
        System.out.println("1. Encrypt a file");
        System.out.println("2. Decrypt a file");
        System.out.println("3.Quit");
        System.out.print("Pick an option: ");
    }


}


//KeyGenerator keyGen = KeyGenerator.getInstance("AES");
//
//keyGen.init(128);
//
//SecretKey secretKey = keyGen.generateKey();