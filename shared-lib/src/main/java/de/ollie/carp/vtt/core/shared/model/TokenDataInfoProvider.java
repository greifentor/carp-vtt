package de.ollie.carp.vtt.core.shared.model;

import java.util.UUID;

public interface TokenDataInfoProvider {
	CoordinatesInfoProvider getCoordinates();

	UUID getId();

	TokenInfoProvider getToken();
}
