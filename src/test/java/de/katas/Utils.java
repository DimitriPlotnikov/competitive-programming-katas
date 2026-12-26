package de.katas;

import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

/** Some helper methods. */
public class Utils {
  public static <T> boolean compareArrays(ArrayList<T> a, ArrayList<T> b, int len) {
    for (int i = 0; i < len; ++i) {
      if (!Objects.equals(a.get(i), b.get(i))) {
        System.out.println(
            "Expected: " + a.stream().map(Object::toString).collect(Collectors.joining(",")));
        System.out.println(
            "Result: " + b.stream().map(Object::toString).collect(Collectors.joining(",")));
        return false;
      }
    }

    return true;
  }
}
