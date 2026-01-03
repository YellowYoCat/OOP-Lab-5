/**
 * @author jjohnson
 * @createdOn 2/6/2023 at 2:35 PM
 * @projectName Lab5
 * @packageName Encrypt.models;
 */
package encrypt.models;

import encrypt.StringEncryptable;

public class VowelReplacer implements StringEncryptable {

    private final char[] vowels = {'A', 'E', 'I', 'O', 'U'};

    @Override
    public String encrypt(String phraseToEncrypt) {
    StringBuilder something = new StringBuilder(phraseToEncrypt);
    char[] nextFromTheVowels = {'Q','V', 'X', 'W', 'P' };
        for (int i = 0; i < something.length(); i++) {
            for (int j = 0; j < vowels.length; j++) {
                if (something.charAt(i) == vowels[j]){
                   something.setCharAt(i, nextFromTheVowels[j]);
                    break;
                }else if (something.charAt(i) == Character.toLowerCase(vowels[j])){
                    something.setCharAt(i, nextFromTheVowels[j]);
                    break;
                }


            }
        }
        return something.toString();
    }

    @Override
    public String decrypt(String phraseToDecrypt) {
        StringBuilder something = new StringBuilder(phraseToDecrypt);
        char[] ahhhh = {'u', 'a', 'e', 'i', 'o'};
        for (int i = 0; i < something.length(); i++) {
            for (int j = 0; j < vowels.length; j++) {
                if (something.charAt(i) == vowels[j]){
                    something.setCharAt(i, ahhhh[j]);
                    break;
                }else if (something.charAt(i) == Character.toLowerCase(vowels[j])){
                    something.setCharAt(i, ahhhh[j]);
                    break;
                }
            }
        }
        return something.toString();
    }




    public String toString(){
        return "VowelReplacer";
    }
}
