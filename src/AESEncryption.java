import javax.crypto.*;
import java.io.File;
import java.io.FileNotFoundException;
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

        SecretKey key = generateKey();
        String keyToString = Base64.getEncoder().encodeToString(key.getEncoded());

        int choice = -1;

        while (choice != 3){

            while (choice <1 || choice > 3)
            {
                menu();
                try{
                    choice = keyboard.nextInt();
                    keyboard.nextLine();
                    if (choice < 1 || choice > 3)
                    {
                        System.out.println("Please enter a valid choice");
                    }
                }catch(Exception e)
                {
                    System.out.println("Please enter a valid choice !");
                    keyboard.nextLine();
                }
            }


            if (choice == 1)
            {
                String fileName = fileName();
                String fileContent = fileContent(fileName);

                String encryptedText = encrypt(fileContent,key);

                System.out.println("Key Generated : " + keyToString);
                System.out.println();

                FileWriter writer = new FileWriter(fileName);
                writer.write(encryptedText);
                writer.close();

                System.out.println("File encrypted successfully !");
                choice = -1;
            }


            else if (choice == 2)
            {
                String fileName = fileName();
                String fileContent = fileContent(fileName);
                boolean keyMatch = false;
                System.out.println("Enter the valid key: ");
                String userKey = keyboard.nextLine();
                while (!keyMatch)
                {
                    if (!(userKey.equals(keyToString)))
                    {
                        System.out.println("Invalid Key, try again: ");
                        userKey = keyboard.nextLine();
                    }
                    else
                    {
                        keyMatch = true;
                        choice = -1;
                    }
                }

                String decryptedText = decrypt(fileContent, key);

                FileWriter writer = new FileWriter(fileName);
                writer.write(decryptedText);
                writer.close();

                System.out.println("Decryption Complete.");
                key = generateKey();
                keyToString = Base64.getEncoder().encodeToString(key.getEncoded());
            }
            else
            {
                System.out.println("Exiting...");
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

    public static String encrypt(String plainText, SecretKey key) throws Exception { //Cipher documentation taken from https://docs.oracle.com/javase/8/docs/api/javax/crypto/Cipher.html
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String cipherText, SecretKey key) throws Exception
    {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] encryptedBytes = Base64.getDecoder().decode(cipherText);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        return new String(decryptedBytes);
    }

    public static String fileName()
    {
        String pattern="^.+\\.txt$";
        String fileName = "";
        while (true){
            Scanner keyboard = new Scanner(System.in);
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
                return fileName;
            }catch(FileNotFoundException e)
            {
                System.out.println("File not found please try again!");
            }
        }
    }

    public static String fileContent(String fileName) throws Exception
    {
        String fileContent = "";
        File inputFile = new File(fileName);
        Scanner input = new Scanner(inputFile);
        while (input.hasNextLine())
        {
            String current = input.nextLine();
            fileContent += current;
            if (input.hasNextLine())
            {
                fileContent += "\n";
            }
        }
        return  fileContent;
    }







}


