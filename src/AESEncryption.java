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
    public static void main(String[] args) throws Exception {
        Scanner keyboard = new Scanner(System.in);
        SecretKey key = null;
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
        String fileName = "";
        if (choice == 1)
        {
            String pattern="^.+\\.txt$";
            String fileContent = "";
            while (true){
                System.out.println("Enter file name: ");
                fileName = keyboard.nextLine();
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
                    fileName = fileName.replace(".txt",""); //the txt is removed keeping only the name of the file.
                    break;
                }catch(Exception FileNotFoundException)
                {
                    System.out.println("File not found please try again!");
                }


            }
            key = generateKey();

            String keyToString = Base64.getEncoder().encodeToString(key.getEncoded());
            String encryptedText = encrypt(fileContent,key);

            System.out.println("Key Generated : " + keyToString);
            System.out.println();

            FileWriter writer = new FileWriter(fileName+"Encrypted.txt");
            writer.write(encryptedText);
            writer.close();

            System.out.println("File encrypted successfully ! New file containing the encrypted text is called : "+fileName+"Encrypted.txt");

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


