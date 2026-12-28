package tools;

import com.trianguloy.urlchecker.modules.companions.SkipRedirectUtility;

import java.util.Arrays;

/** Standalone regression cases for the local redirect parser. */
public class SkipRedirectFragmentTest {
    public static void main(String[] args) {
        String fragment = "https://outer.test/#route?url=https://inner.test/";
        check(fragment, fragment);
        String unrelated = "https://outer.test/?x=1#route?url=https://inner.test/";
        check(unrelated, unrelated);
        check("https://outer.test/?url=https://inner.test/#route", "https://inner.test/", "url");
        check("https://outer.test/?url=https%3A%2F%2Finner.test%2F%23ok", "https://inner.test/#ok", "url");
    }

    private static void check(String input, String expected, String... steps) {
        var result = SkipRedirectUtility.skip(input);
        if (!expected.equals(result.url) || !Arrays.asList(steps).equals(result.steps)) {
            throw new AssertionError(input + " -> " + result.url + " " + result.steps);
        }
    }
}
