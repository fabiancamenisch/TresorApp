package ch.bbw.pr.tresorbackend.util;

import org.jasypt.util.text.AES256TextEncryptor;

/**
 * EncryptUtil
 * @author Fabian Camenisch
 */
public class EncryptUtil {

   private final AES256TextEncryptor textEncryptor;

   public EncryptUtil(String secretKey) {
      String pepper = "BBW_PEPPER";

      textEncryptor = new AES256TextEncryptor();
      textEncryptor.setPassword(secretKey + pepper);
   }

   public String encrypt(String data) {
      return textEncryptor.encrypt(data);
   }

   public String decrypt(String data) {
      return textEncryptor.decrypt(data);
   }
}