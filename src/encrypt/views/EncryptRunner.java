/**
 * @author jjohnson
 * @createdOn 2/7/2023 at 10:51 AM
 * @projectName Lab5
 * @packageName encrypt.views;
 */
package encrypt.views;

import encrypt.StringEncryptable;
import encrypt.models.Cutter;
import encrypt.models.Doubler;
import encrypt.models.OwnEncrypt;
import encrypt.models.VowelReplacer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;

public class EncryptRunner {



    private ArrayList<Doubler> dub = new ArrayList<>();
    private ArrayList<Cutter> cutme = new ArrayList<>();
    private ArrayList<VowelReplacer> help = new ArrayList<>();
    private ArrayList<OwnEncrypt> plz = new ArrayList<>();
    private ArrayList<StringEncryptable> encryptableArrayList = new ArrayList<>();

    ArrayList<String> input = new ArrayList<>();

    private EncryptUI ui = new EncryptUI();
    private Doubler doub = new Doubler();
    private Cutter cut = new Cutter();
    private VowelReplacer vow = new VowelReplacer();
    private OwnEncrypt own = new OwnEncrypt();


    public void run() {

        boolean usingProgram = true;

        do {
            int selection = ui.mainMenu();
            switch (selection) {
                case 1: //add
                    addEncrypter();
                    break;
                case 2: //view the list
                    viewList();
                    break;
                case 3: //clear the list
                    clearList();
                    break;
                case 4: //enter string
                    enterString();
                    break;
                case 5: //encrypt
                    encryptMessage();
                    break;
                case 6: // decrypt
                    decryptMessage();
                    break;
                case 7: // view the state of the string
                    viewMessage();
                    break;
                case 8: //exit
                    usingProgram = false;
                    ui.goodBye();
                    break;

            }
        } while (usingProgram);
    }

    private int decryptMessage() {
        int input = -1;
        switch (input){
            case 1:
                Console.writeLn(doub.decrypt(Console.getStringInput(ui.getUserInput())));
                break;
            case 2:
                    Console.writeLn(cut.decrypt(Console.getStringInput(ui.getUserInput())));
                    break;
            case 3:
                Console.writeLn(vow.decrypt(Console.getStringInput(ui.getUserInput())));
                break;
            case 4:
                Console.writeLn(own.decrypt(Console.getStringInput(ui.getUserInput())));
                break;



        }
        return input;
    }

    private void addEncrypter() {
        int selection = ui.displayEncrypts();
        switch (selection) {
            case 1: // doubler
                doub.toString();
                encryptableArrayList.add(doub);
                break;
            case 2: // cutter
                cut.toString();
                encryptableArrayList.add(cut);
                break;
            case 3: // vowel replacer
                vow.toString();
                encryptableArrayList.add(vow);
                break;
            case 4: // own encryption
                own.toString();
                encryptableArrayList.add(own);
                break;

        }

    }

    private void viewList() {
        for (int i = 0; i < encryptableArrayList.size(); i++) {
            Console.writeLn((encryptableArrayList.toString()));
        }


    }

    private void clearList() {
        encryptableArrayList.clear();

    }

    private void enterString() {
        ui.getUserInput();


    }

    private String encryptMessage() {
        String input = ui.getUserInput();
        for (int i = 0; i < input.length(); i++) {
            int code = 4;
            if (code == 1) {
                String cry = doub.encrypt(input);
                Console.writeLn(input);
                Console.writeLn(cry);
            } else if (code == 2) {
                String de = cut.encrypt(input);
                Console.writeLn(de);
                return de;

            } else if (code == 3) {
                String sd = vow.encrypt(input);
                Console.writeLn(sd);
                return sd;
            } else if (code == 4) {
                String th = own.encrypt(input);
                Console.writeLn(th);
                return th;
            }

        }

        return null;

//        int input = -1;
//        switch (input) {
//            case 1:
//                Console.writeLn(doub.encrypt(Console.getStringInput(ui.getUserInput())));
//                break;
//            case 2:
//                Console.writeLn(cut.encrypt(Console.getStringInput(ui.getUserInput())));
//                break;
//            case 3:
//                Console.writeLn(vow.encrypt(Console.getStringInput(ui.getUserInput())));
//                break;
//            case 4:
//                Console.writeLn(own.encrypt(Console.getStringInput(ui.getUserInput())));
//                break;

        }










    private void viewMessage () {


    }
}
