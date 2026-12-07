package de.ollie.carp.vtt.core.shared.model;

import java.util.UUID;

public interface TokenInfoProvider {
	UUID getId();

	byte[] getImage();

	String getName();

	TokenSize getTokenSize();
}
