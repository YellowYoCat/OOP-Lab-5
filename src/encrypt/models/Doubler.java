/**
 * @author jjohnson
 * @createdOn 2/6/2023 at 2:34 PM
 * @projectName Lab5
 * @packageName Encrypt.models;
 */
package encrypt.models;


import encrypt.StringEncryptable;

public class Doubler implements StringEncryptable {


    @Override
    public String encrypt(String phraseToEncrypt) {
       return phraseToEncrypt + phraseToEncrypt;
    }

    @Override
    public String decrypt(String phraseToDecrypt) {
       return phraseToDecrypt.substring(phraseToDecrypt.length() /2);
    }

    public String toString(){
        return "Doubler";
    }
}
