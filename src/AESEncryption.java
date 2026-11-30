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

            String fileName = "";
            if (choice == 1)
            {

                String fileContent = fileSearcher();

                String encryptedText = encrypt(fileContent,key);

                System.out.println("Key Generated : " + keyToString);
                System.out.println();

                FileWriter writer = new FileWriter("EncryptedText.txt");
                writer.write(encryptedText);
                writer.close();

                System.out.println("File encrypted successfully ! New file containing the encrypted text is called : EncryptedText.txt");
                choice = -1;
            }
            else if (choice == 2)
            {
                String fileContent = fileSearcher();
                boolean keyMatch = false;
                while (!keyMatch)
                {
                    System.out.println("Enter the valid key: ");
                    String userKey = keyboard.nextLine();
                    if (!(userKey.equals(keyToString)))
                    {
                        System.out.println("Invalid Key, try again.");
                        System.out.println(keyToString);
                        System.out.println(userKey);
                    }
                    else
                    {
                        keyMatch = true;
                    }
                }
                //the keyMatch is working fine. Next few step is to actually decrypt if the keys are the same. Also when the user is done reset the choice with -1 so it goes back to the start of the loop.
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
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(cipherText));
        return new String(decryptedBytes);
    }

    public static String fileSearcher() throws Exception
    {
        String fileContent = "";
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
                fileContent = "";
                while (input.hasNext())
                {
                    String current = input.next();
                    fileContent += current;
                    fileContent += " ";
                }
                return  fileContent;
            }catch(Exception FileNotFoundException)
            {
                System.out.println("File not found please try again!");
            }
        }
    }






}


