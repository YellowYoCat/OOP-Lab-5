/**
 * @author jjohnson
 * @createdOn 2/6/2023 at 2:35 PM
 * @projectName Lab5
 * @packageName Encrypt.models;
 */
package encrypt.models;

import encrypt.StringEncryptable;


public class Cutter implements StringEncryptable {

    @Override
    public String encrypt(String phraseToEncrypt) {
        int doub = phraseToEncrypt.length() - (phraseToEncrypt.length()/2);
        String firstPart = phraseToEncrypt.substring(0, doub);
        String lastPart = phraseToEncrypt.substring(doub);
        return firstPart + lastPart;
    }

    @Override
    public String decrypt(String phraseToDecrypt) {
        String firstPart = phraseToDecrypt.substring(0,phraseToDecrypt.length()/2);
        String lastPart = phraseToDecrypt.substring(phraseToDecrypt.length()/2);
        return lastPart + firstPart;
    }



    public String toString(){
        return "Cutter";
    }



}
