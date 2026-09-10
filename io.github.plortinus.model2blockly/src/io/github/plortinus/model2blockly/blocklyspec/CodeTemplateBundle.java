package io.github.plortinus.model2blockly.blocklyspec;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Backwards-compatible transport for per-language block code templates.
 *
 * <p>The generated EMF intermediate model historically exposes one
 * {@code codeTemplate} string.  This codec lets adapters carry multiple
 * language templates through that field without changing the serialized model
 * schema.  Plain strings remain valid legacy templates.</p>
 */
public final class CodeTemplateBundle {

	private static final String PREFIX = "@@M2B_CODE_TEMPLATES_V1@@\n";

	private CodeTemplateBundle() {
	}

	public static String encode(Map<String, String> templates) {
		if (templates == null || templates.isEmpty()) return null;
		StringBuilder result = new StringBuilder(PREFIX);
		for (Map.Entry<String, String> entry : templates.entrySet()) {
			String language = normalizeLanguage(entry.getKey());
			String template = entry.getValue();
			if (language == null || template == null) continue;
			result.append(language).append('=')
				.append(Base64.getEncoder().encodeToString(template.getBytes(StandardCharsets.UTF_8)))
				.append('\n');
		}
		return result.length() == PREFIX.length() ? null : result.toString();
	}

	public static Map<String, String> decode(String encoded) {
		Map<String, String> result = new LinkedHashMap<>();
		if (encoded == null) return result;
		if (!encoded.startsWith(PREFIX)) {
			result.put("default", encoded);
			return result;
		}
		String body = encoded.substring(PREFIX.length());
		for (String line : body.split("\\R")) {
			int separator = line.indexOf('=');
			if (separator <= 0) continue;
			String language = normalizeLanguage(line.substring(0, separator));
			if (language == null) continue;
			try {
				String template = new String(
					Base64.getDecoder().decode(line.substring(separator + 1)),
					StandardCharsets.UTF_8);
				result.put(language, template);
			} catch (IllegalArgumentException ignored) {
				// Ignore malformed entries and keep the remaining templates usable.
			}
		}
		return result;
	}

	public static String normalizeLanguage(String language) {
		if (language == null || language.isBlank()) return null;
		String normalized = language.trim().toLowerCase(Locale.ROOT);
		return switch (normalized) {
			case "js", "javascript", "javascript-es5", "ecmascript" -> "javascript";
			case "py", "python", "python3" -> "python";
			case "lua", "lua5", "lua5.1" -> "lua";
			case "php", "php7" -> "php";
			case "dart", "dart2" -> "dart";
			default -> normalized.replaceAll("[^a-z0-9_-]", "-");
		};
	}
}
