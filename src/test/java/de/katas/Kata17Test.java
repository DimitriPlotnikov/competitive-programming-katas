package de.katas;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Kata17Test {

  @Test
  public void testInput01() {
    var i = "A man, a plan, a canal: Panama";
    var v = new Kata17().isPalindrome(i);

    Assertions.assertTrue(v);
  }

  @Test
  public void testInput02() {
    var i = "...a,,,,";
    var v = new Kata17().isPalindrome(i);

    Assertions.assertTrue(v);
  }

  @Test
  public void testInput03() {
    var i = ".,";
    var v = new Kata17().isPalindrome(i);

    Assertions.assertTrue(v);
  }
}
