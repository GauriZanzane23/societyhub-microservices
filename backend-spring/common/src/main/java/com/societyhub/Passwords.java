package com.societyhub;
import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Passwords {
  static byte[] derive(String p, byte[] salt) {
    try {
      return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
          .generateSecret(new PBEKeySpec(p.toCharArray(), salt, 210_000, 256)).getEncoded();
    } catch (GeneralSecurityException e) { throw new IllegalStateException(e); }
  }
  public static String hash(String p) {
    byte[] salt = new byte[16];
    new SecureRandom().nextBytes(salt);
    var b = Base64.getEncoder();
    return b.encodeToString(salt) + ":" + b.encodeToString(derive(p, salt));
  }
  public static boolean matches(String p, String stored) {
    String[] s = stored.split(":");
    var b = Base64.getDecoder();
    return MessageDigest.isEqual(derive(p, b.decode(s[0])), b.decode(s[1]));
  }
}
