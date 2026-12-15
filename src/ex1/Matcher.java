package ex1;

/**
 * Checks whether a list of measured values matches the expected values.
 * Measured values above {@code clipLimit} are treated as {@code clipLimit};
 * every value must then be within {@code delta} of the expected one.
 */
public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (actual.length != expected.length)
			return false;

		for (int i = 0; i < actual.length; i++) {
			if (!isWithinDelta(expected[i], clip(actual[i], clipLimit), delta))
				return false;
		}
		return true;
	}

	private static int clip(int value, int clipLimit) {
		return Math.min(value, clipLimit);
	}

	private static boolean isWithinDelta(int expected, int actual, int delta) {
		return Math.abs(expected - actual) <= delta;
	}
}
