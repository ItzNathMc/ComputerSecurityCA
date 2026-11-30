import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.io.File;
import java.security.NoSuchAlgorithmException;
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
                keyboard.nextLine();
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
        if (choice == 1)
        {
            String pattern="^.+\\.txt$";

            while (true){
                System.out.println("Enter file name: ");
                String fileName = keyboard.nextLine();
                if (!(fileName.matches(pattern)))
                {
                    System.out.println("Please enter a valid file name !");
                    continue;
                }
                try{
                    File inputFile = new File(fileName);
                    Scanner input = new Scanner(inputFile);
                    while (input.hasNext())
                    {
                        System.out.print(input.next() + " ");
                        System.out.println();
                    }
                    break;
                }catch(Exception FileNotFoundException)
                {
                    System.out.println("File not found please try again!");
                }
            }

        }

    }

    public static void menu()
    {
        System.out.println("--- Menu ---");
        System.out.println("1. Encrypt a file");
        System.out.println("2. Decrypt a file");
        System.out.println("3. Quit");
        System.out.print("Pick an option: ");
    }

    public static SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        return keyGen.generateKey();
    }

    public static String encrypt(String plainText, SecretKey key)
    {
//for next time:  cipher the plain text and use key to encrypt
    }

    public static Strign decrypt(String cipherText,  SecretKey key)
    {

    }



}


