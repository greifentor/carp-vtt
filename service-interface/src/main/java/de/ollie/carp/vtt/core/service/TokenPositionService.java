package de.ollie.carp.vtt.core.service;

import de.ollie.carp.vtt.core.service.model.event.TokenPositionUpdateEvent;
import java.util.UUID;

public interface TokenPositionService {
	void delete(UUID tokenPositionId);

	void updateTokenPosition(TokenPositionUpdateEvent tokenPositionUpdateEvent);
}
