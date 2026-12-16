package de.ollie.carp.vtt.core.service.model;

import de.ollie.carp.vtt.core.shared.model.CoordinatesInfoProvider;
import java.math.BigDecimal;

@Deprecated
public interface Coordinates extends CoordinatesInfoProvider {
	@Deprecated
	@Override
	BigDecimal getFieldX();

	@Deprecated
	@Override
	BigDecimal getFieldY();

	@Deprecated
	void setFieldX(BigDecimal fieldX);

	@Deprecated
	void setFieldY(BigDecimal fieldY);
}
