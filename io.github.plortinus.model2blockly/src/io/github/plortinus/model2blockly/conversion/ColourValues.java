package io.github.plortinus.model2blockly.conversion;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Colour literals accepted by the .m2b grammar and by Ecore {@code colour}
 * annotations. Blockly itself accepts HSV hues (0–360, recommended),
 * {@code #RRGGBB} strings and W3C colour names. The DSL keeps hues as the
 * stored value so generated block JSON stays in the cohesive HSV palette;
 * names are a concrete-syntax convenience mapped to those hues.
 */
public final class ColourValues {

	public static final int DEFAULT_HUE = 200;

	private static final Map<String, Integer> NAMES;

	static {
		Map<String, Integer> names = new LinkedHashMap<>();
		names.put("red", 0);
		names.put("maroon", 0);
		names.put("orange", 20);
		names.put("yellow", 65);
		names.put("olive", 65);
		names.put("lime", 90);
		names.put("green", 120);
		names.put("teal", 160);
		names.put("cyan", 180);
		names.put("aqua", 180);
		names.put("blue", 210);
		names.put("navy", 230);
		names.put("purple", 260);
		names.put("fuchsia", 300);
		names.put("magenta", 290);
		names.put("pink", 330);
		NAMES = Collections.unmodifiableMap(names);
	}

	private ColourValues() {
	}

	public static Map<String, Integer> names() {
		return NAMES;
	}

	public static int parse(String raw) {
		if (raw == null || raw.isBlank()) {
			throw new IllegalArgumentException("Colour value is empty.");
		}
		String value = unquote(raw.trim());
		if (value.matches("\\d+")) {
			int hue = Integer.parseInt(value);
			if (hue < 0 || hue > 360) {
				throw new IllegalArgumentException(
						"Colour hue must be between 0 and 360, got " + hue + ".");
			}
			return hue;
		}
		Integer named = NAMES.get(value.toLowerCase(Locale.ROOT));
		if (named == null) {
			throw new IllegalArgumentException(
					"Unknown colour '" + value + "'. Use a hue 0-360 or a name such as red, green or blue.");
		}
		return named;
	}

	public static Integer tryParse(String raw) {
		try {
			return parse(raw);
		} catch (RuntimeException ignored) {
			return null;
		}
	}

	private static String unquote(String value) {
		if (value.length() >= 2) {
			char first = value.charAt(0);
			char last = value.charAt(value.length() - 1);
			if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
				return value.substring(1, value.length() - 1);
			}
		}
		return value;
	}
}
