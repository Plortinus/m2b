package io.github.plortinus.model2blockly.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.github.plortinus.model2blockly.conversion.ColourValues;

class ColourValuesTest {

	@Test
	@DisplayName("HSV hues 0-360 are kept as-is")
	void hueIsPreserved() {
		assertEquals(0, ColourValues.parse("0"));
		assertEquals(260, ColourValues.parse("260"));
		assertEquals(360, ColourValues.parse("360"));
	}

	@Test
	@DisplayName("W3C-style names map to Blockly HSV hues")
	void namesMapToHues() {
		assertEquals(0, ColourValues.parse("red"));
		assertEquals(120, ColourValues.parse("Green"));
		assertEquals(210, ColourValues.parse("blue"));
		assertEquals(260, ColourValues.parse("purple"));
		assertEquals(20, ColourValues.parse("orange"));
		assertEquals(65, ColourValues.parse("yellow"));
		assertEquals(290, ColourValues.parse("magenta"));
	}

	@Test
	@DisplayName("Unknown names and out-of-range hues are rejected")
	void invalidValuesAreRejected() {
		assertThrows(IllegalArgumentException.class, () -> ColourValues.parse("chartreuse"));
		assertThrows(IllegalArgumentException.class, () -> ColourValues.parse("400"));
		assertNull(ColourValues.tryParse("chartreuse"));
	}
}
