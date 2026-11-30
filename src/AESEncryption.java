import java.io.File;
import java.util.Scanner;
import java.io.IOException;
public class AESEncryption {
    public static void main(String[] args) throws IOException
    {
        Scanner keyboard = new Scanner(System.in);
        menu();
        int choice;
        try{
            choice = keyboard.nextInt();
            while (choice != 1 && choice != 2 && choice != 3)
            {
                System.out.println("Please enter a valid choice !");
                menu();
                choice = keyboard.nextInt();

            }
        } catch (Exception e) {
            System.out.println("Only numbers allowed.");
            menu();
        }
        "Test";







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