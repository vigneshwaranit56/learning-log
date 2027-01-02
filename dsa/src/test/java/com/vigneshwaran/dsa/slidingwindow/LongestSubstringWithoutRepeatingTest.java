package com.vigneshwaran.dsa.slidingwindow;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LongestSubstringWithoutRepeatingTest {

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcabcbb, 3",
            "bbbbb, 1",
            "pwwkew, 3",
            "'', 0",
            "abba, 2",
            "dvdf, 3"
    })
    void findsLongestWindow(String input, int expected) {
        assertThat(LongestSubstringWithoutRepeating.lengthOfLongestSubstring(input)).isEqualTo(expected);
    }
}
