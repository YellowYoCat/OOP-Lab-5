/**
 * @author jjohnson
 * @createdOn 2/6/2023 at 2:37 PM
 * @projectName Lab5
 * @packageName Encrypt;
 */
package encrypt.views;


import encrypt.models.Cutter;
import encrypt.models.Doubler;
import encrypt.models.OwnEncrypt;
import encrypt.models.VowelReplacer;

import java.util.ArrayList;

public class EncryptUI {


    private Doubler dub = new Doubler();
    private Cutter cut =  new Cutter();
    private VowelReplacer vow = new VowelReplacer();
    private OwnEncrypt own = new OwnEncrypt();

    public int mainMenu(){
        int selection = -1;
        do{
            Console.writeLn("Select your option: ", Console.TextColor.BLUE);
            Console.writeLn("""
                    1. Add the encrypters
                    2. View the list of encrypters
                    3. Clear the list of encrypters
                    4. Enter the string input
                    5. encrypt the string
                    6. decrypt the string
                    7. View current state of encryption
                    8. Exit
                    """);
            selection = Console.getIntInput(" Your Selection", Console.TextColor.CYAN);
            if (selection < 1 || selection > 8){
                selection = -1;
                Console.writeLn("Invalided option choose only 1-8!");
            }

        }while (selection == -1);
        return selection;
    }

    public void goodBye(){
        Console.writeLn("GoodBye! Thanks for playing", Console.TextColor.YELLOW);

    }
    private void addHorizontalLine(){
        Console.writeLn("-------------------------------", Console.TextColor.GREEN);
    }

    public int displayEncrypts(){
        addHorizontalLine();
        int selection = -1;
        do{
            Console.writeLn("What kind of encyption do you want to use?");
            Console.writeLn("""
                1. Doubler
                2. Cutter
                3. Vowel Replacer
                4. own Encrypt
                """);
            selection = Console.getIntInput("your selection", Console.TextColor.CYAN);
            if (selection < 1 || selection > 4){
                selection = -1;
                Console.writeLn("invalid option, choose 1-4 only", Console.TextColor.RED);
            }
        }while (selection == -1);
       return selection;

    }
    public String getUserInput(){
       String input =  Console.getStringInput("Enter the message you want to Encrypt.");
        return input;
    }

/*    public String viewTheMessage(){
        String input =
        return input;
    }*/



//    public String encryptMessage(String input){
//        for (int i = 0; i < input.length(); i++) {
//            int code = 4;
//
//            if (code == 1) {
//                String cry = dub.encrypt(input);
//                return cry;
//            } else if (code == 2) {
//                String de = cut.encrypt(input);
//                return de;
//
//            } else if (code == 3) {
//                String sd = vow.encrypt(input);
//                return sd;
//            } else if (code == 4) {
//                String th = own.encrypt(input);
//                return th;
//            }
//
//        }
//
//        return null;
//    }


//    public String decryptMessage(String input){
//        for (int i = 0; i < input.length(); i++) {
//            int code = 4;
//
//            if (code == 1) {
//                String decrypted = dub.decrypt(input);
//                return decrypted;
//            } else if (code == 2) {
//                String de = cut.decrypt(input);
//                return de;
//
//            } else if (code == 3) {
//                String sd = vow.decrypt(input);
//                return sd;
//            } else if (code == 4) {
//                String th = own.decrypt(input);
//                return th;
//            }
//
//        }
//
//        return null;
//
//
//    }









}
