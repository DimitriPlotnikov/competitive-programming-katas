package de.katas;

/** 125. Valid Palindrome */
public class Kata17 {

  public boolean isPalindrome(String s) {

    int l = 0, r = s.length() - 1;
    // System.out.println(alphanum);
    while (l < r) {

      while (!Character.isLetterOrDigit(s.charAt(l)) && l < r) {
        // System.out.println("l: skipping: " + s.charAt(l) + " l at " + l);
        ++l;
      }
      while (!Character.isLetterOrDigit(s.charAt(r)) && r > l) {
        // System.out.println("r: skipping: " + s.charAt(r) + " r at " + r);
        --r;
      }
      // System.out.println(
      //    String.format(
      //        "l: %d [l] = %s r: %d [r] %s", l, alphanum.charAt(l), r, alphanum.charAt(r)));
      if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
        // System.out.println(s.charAt(l) + " != " + s.charAt(r));
        return false;
      }

      ++l;
      --r;
    }
    return true;
  }
}
