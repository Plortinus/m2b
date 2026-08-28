package io.github.plortinus.model2blockly.conversion;

import org.eclipse.xtext.common.services.DefaultTerminalConverters;
import org.eclipse.xtext.conversion.ValueConverter;
import org.eclipse.xtext.conversion.ValueConverterException;
import org.eclipse.xtext.conversion.IValueConverter;
import org.eclipse.xtext.conversion.impl.AbstractNullSafeConverter;
import org.eclipse.xtext.nodemodel.INode;

/**
 * Converts {@code colour} literals: integer HSV hues and W3C-style names.
 */
public class Model2BlocklyValueConverterService extends DefaultTerminalConverters {

	@ValueConverter(rule = "ColourValue")
	public IValueConverter<Integer> ColourValue() {
		return new AbstractNullSafeConverter<Integer>() {
			@Override
			protected Integer internalToValue(String string, INode node) {
				try {
					return ColourValues.parse(string);
				} catch (IllegalArgumentException ex) {
					throw new ValueConverterException(ex.getMessage(), node, ex);
				}
			}

			@Override
			protected String internalToString(Integer value) {
				return String.valueOf(value);
			}
		};
	}
}
