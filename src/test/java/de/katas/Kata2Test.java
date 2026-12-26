package de.katas;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Kata2Test {

  @Test
  public void testInputs1() {
    // Return 6, and the first 6 characters of the input array should be:
    // ["a","2","b","2","c","3"]
    // Explanation: The groups are "aa", "bb", and "ccc". This compresses to "a2b2c3".
    char testData[] = new char[] {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
    int dataLen = new Kata2().compress(testData);
    Assertions.assertEquals(6, dataLen);

    ArrayList<Character> goldList =
        "a2b2c3".chars().mapToObj(c -> (char) c).collect(Collectors.toCollection(ArrayList::new));

    ArrayList<Character> resList =
        new ArrayList<>(
            IntStream.range(0, testData.length)
                .mapToObj(i -> testData[i])
                .collect(Collectors.toList()));
    Assertions.assertTrue(Utils.compareArrays(goldList, resList, dataLen));
  }

  @Test
  public void testInputs2() {
    // Output: Return 1, and the first character of the input array should be: ["a"]
    // Explanation: The only group is "a", which remains uncompressed since it's a single
    // character.
    char testData[] = new char[] {'a'};
    int dataLen = new Kata2().compress(testData);
    Assertions.assertEquals(1, dataLen);
    // Assertions.assertTrue(compareCharArrays("a".toCharArray(), testData, dataLen));
  }

  @Test
  public void testInputs3() {
    // Output: Return 4, and the first 4 characters of the input array should be:
    // ["a","b","1","2"].
    // Explanation: The groups are "a" and "bbbbbbbbbbbb". This compresses to "ab12".
    char testData[] = new char[] {'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b'};
    int dataLen = new Kata2().compress(testData);
    Assertions.assertEquals(4, dataLen);
    // Assertions.assertTrue(compareCharArrays("ab12".toCharArray(), testData, dataLen));
  }

  @Test
  public void testInputs4() {
    // Output: Return 4, and the first 4 characters of the input array should be:
    // ["a","b","1","2"].
    // Explanation: The groups are "a" and "bbbbbbbbbbbb". This compresses to "ab12".
    char testData[] = new char[] {'a', 'b', 'c'};
    int dataLen = new Kata2().compress(testData);
    Assertions.assertEquals(3, dataLen);
    // Assertions.assertTrue(compareCharArrays("abc".toCharArray(), testData, dataLen));
  }
}
