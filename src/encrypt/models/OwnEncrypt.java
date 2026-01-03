/**
 * @author jjohnson
 * @createdOn 2/6/2023 at 2:36 PM
 * @projectName Lab5
 * @packageName Encrypt.models;
 */
package encrypt.models;

import encrypt.StringEncryptable;

public class OwnEncrypt implements StringEncryptable {

    private final char[] the = {'T', 'H', 'E'};





    @Override
    public String encrypt(String phraseToEncrypt) {
        StringBuilder something = new StringBuilder(phraseToEncrypt);
        char[] joeMama = {'J', 'O', 'E', 'M', 'A' };
        for (int i = 0; i < something.length(); i++) {
            for (int j = 0; j < the.length; j++) {
                if (something.charAt(i) == the[j]){
                    something.setCharAt(i,joeMama[j]);
                    break;
                }else if (something.charAt(i) == Character.toLowerCase(the[j])){
                    something.setCharAt(i, joeMama[j]);
                    break;
                }


            }
        }
        return something.toString();
    }


    @Override
    public String decrypt(String phraseToDecrypt) {

            StringBuilder something = new StringBuilder(phraseToDecrypt);
            char[] theGoat = {'t', 'h', 'e'};
            for (int i = 0; i < something.length(); i++) {
                for (int j = 0; j < the.length; j++) {
                    if (something.charAt(i) == the[j]){
                        something.setCharAt(i, theGoat[j]);
                        break;
                    }else if (something.charAt(i) == Character.toLowerCase(the[j])){
                        something.setCharAt(i, theGoat[j]);
                        break;
                    }
                }
            }
            return something.toString();
        }


        public String toString(){
        return "OwnEncrypt";
        }


    }

