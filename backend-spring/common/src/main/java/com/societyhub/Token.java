package com.societyhub;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/** Signed login token that every service can check on its own. */
public class Token {
  static String secret;
  static String sign(String data) {
    try {
      var mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
      return Base64.getUrlEncoder().withoutPadding().encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
    } catch (GeneralSecurityException e) { throw new IllegalStateException(e); }
  }
  public static String create(Object uid, Object role) {
    String data = uid + "." + role + "." + (System.currentTimeMillis() + 8 * 3600_000L);
    return data + "." + sign(data);
  }
  /** Returns {uid, role}, or null if the token is invalid or expired. */
  public static String[] read(String token) {
    int i = token.lastIndexOf('.');
    if (i < 0 || !MessageDigest.isEqual(sign(token.substring(0, i)).getBytes(), token.substring(i + 1).getBytes())) return null;
    String[] p = token.substring(0, i).split("\\.");
    return Long.parseLong(p[2]) > System.currentTimeMillis() ? p : null;
  }
}
