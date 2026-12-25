package com.societyhub;
import java.io.*;
import java.nio.file.*;
import java.util.Properties;

/** Settings live in societyhub.properties in your user folder, outside the code. */
public class Config {
  public static String get(String key) {
    var p = new Properties();
    try (var in = Files.newInputStream(Path.of(System.getProperty("user.home"), "societyhub.properties"))) {
      p.load(in);
    } catch (IOException e) { throw new UncheckedIOException(e); }
    String v = p.getProperty(key, "").trim();
    if (v.isEmpty()) throw new IllegalStateException("Missing setting: " + key);
    return v;
  }
}
