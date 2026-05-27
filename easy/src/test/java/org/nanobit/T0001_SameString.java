package org.nanobit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.platform.commons.util.StringUtils;

import java.util.Locale;
import java.util.stream.Stream;

public class T0001_SameString {

    /**
     * Вычисляет процент совпадения двух строк.
     *
     * @param value    первая строка
     * @param sentence вторая строка
     * @return процент совпадения от 0 до 100
     */
    public static double matchPercent(String value, String sentence) {
        return sentence.compareToIgnoreCase(value);
    }



    @ParameterizedTest
    @MethodSource("data")
      public void check(String value, String sentence, double expected) {
        double result = matchPercent(value, sentence);
        System.out.println(result);
        Assertions.assertEquals(expected, result);
    }

    public static Stream<Arguments> data() {
        return Stream.of(
                Arguments.of("контракт", "контрак", 87.5),
                Arguments.of("апельсин", "велосипед", 0.0)
        );
    }

}
