import javax.crypto.*;
import java.io.File;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Scanner;
import java.io.IOException;
public class AESEncryption {
    public static void main(String[] args) throws IOException, NoSuchAlgorithmException {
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
            String fileContent = "";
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
                    fileContent = "";
                    while (input.hasNext())
                    {
                        String current = input.next();
                        fileContent += current;
                        fileContent += " ";
                    }
                    break;
                }catch(Exception FileNotFoundException)
                {
                    System.out.println("File not found please try again!");
                }


            }
            System.out.println(fileContent);

            SecretKey key = generateKey();

            String keyToString = Base64.getEncoder().encodeToString(key.getEncoded());
            System.out.println("Key Generated : " + keyToString);

            FileWriter writer = new FileWriter("fileName"+"Encrypted.txt");
            writer.write();
            writer.close();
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

    public static String encrypt(String plainText, SecretKey key) throws Exception { //Cipher documentation taken from https://docs.oracle.com/javase/8/docs/api/javax/crypto/Cipher.html
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }






}


