package org.nanobit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;


/**
     Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

     An input string is valid if:

     Open brackets must be closed by the same type of brackets.
     Open brackets must be closed in the correct order.
     Every close bracket has a corresponding open bracket of the same type.

     Example 1:
     Input: s = "()"
     Output: true

     Example 2:
     Input: s = "()[]{}"
     Output: true

     Example 3:
     Input: s = "(]"
     Output: false

     Example 4:
     Input: s = "([])"
     Output: true

     Example 5:
     Input: s = "([)]"
     Output: false
 */
public class P0020_ValidParentheses {


    public static boolean isValid(String s) {

        return true;
    }



    @ParameterizedTest
    @MethodSource("data")
    public void check(String input, boolean expected) {
        boolean result = isValid(input);
        Assertions.assertEquals(expected, result);
    }

    public static Stream<Arguments> data() {
        return Stream.of(
                Arguments.of("()", true),
                Arguments.of("()[]{}", true),
                Arguments.of("(]", false),
                Arguments.of("([])", true),
                Arguments.of("([)]", false)
        );
    }

}
