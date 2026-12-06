
//SecretKey documentation taken from https://docs.oracle.com/javase/8/docs/api/javax/crypto/SecretKey.html as well as
//Cipher documentation taken from https://docs.oracle.com/javase/8/docs/api/javax/crypto/Cipher.html

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Scanner;

public class AESEncryption {
    public static void main(String[] args) throws IOException, NoSuchAlgorithmException {
        Scanner keyboard = new Scanner(System.in);
        SecretKey key = null;
        String keyToString = "";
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
                key = generateKey();
                keyToString = Base64.getEncoder().encodeToString(key.getEncoded());
                String file = getFileName(keyboard);
                String fileName = file.substring(0, file.lastIndexOf("."));
                String fileContent = null;
                try {
                    fileContent = getFileContent(file);
                } catch (Exception e) {
                    System.out.println("File reading failed, try again.");
                    choice = -1;
                    continue;
                }

                String encryptedText = null;
                try {
                    encryptedText = encrypt(fileContent,key);
                } catch (Exception e) {
                    System.out.println("Encryption Failed, try again.");
                    choice = -1;
                    continue;
                }

                System.out.println("Key Generated : " + keyToString);
                System.out.println();

                FileWriter writer = new FileWriter(fileName+"Encrypted.txt");
                writer.write(encryptedText);
                writer.close();

                System.out.println("File encrypted successfully !");
                System.out.println("Decrypt using : "+fileName+"Encrypted.txt");
                choice = -1;
            }


            else if (choice == 2)
            {
                String file = getFileName(keyboard);
                String fileName = null;
                try{
                fileName = file.substring(0, file.lastIndexOf("E"));
                }
                catch(Exception e)
                {
                    System.out.println("File isnt encrypted, try again.");
                    choice = -1;
                    continue;
                }
                String fileContent = null;
                try {
                    fileContent = getFileContent(file);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                String decryptedText = null;
                try {
                    System.out.println("Enter the valid key: ");
                    String userKey = keyboard.nextLine();
                    SecretKey userKeyToSecure = stringToKey(userKey);
                    decryptedText = decrypt(fileContent, userKeyToSecure);

                } catch (Exception e) {
                    System.out.println("key is wrong, try again!");
                    choice =-1;
                    continue;
                }

                FileWriter writer = new FileWriter(fileName+"Decrypted.txt");
                writer.write(decryptedText);
                writer.close();

                System.out.println("Decryption Complete.");
                choice = -1;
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

    public static String encrypt(String plainText, SecretKey key) throws Exception {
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

    public static String getFileName(Scanner keyboard)
    {
        String pattern="^.+\\.txt$";
        String file = "";
        while (true){
            System.out.println("Enter file name: ");
            file = keyboard.nextLine();
            if (!(file.matches(pattern)))
            {
                System.out.println("Please enter a valid file name !");
                continue;
            }
            try{
                File inputFile = new File(file);
                Scanner input = new Scanner(inputFile);
                input.close();
                return file;
            }catch(FileNotFoundException e)
            {
                System.out.println("File not found please try again!");
            }
        }
    }

    public static String getFileContent(String file) throws Exception
    {
        String fileContent = "";
        File inputFile = new File(file);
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
        input.close();
        return  fileContent;
    }

    public static SecretKey stringToKey(String keyString) {
        byte[] decodedKey = Base64.getDecoder().decode(keyString);
        return new SecretKeySpec(decodedKey, "AES");
    }


}



