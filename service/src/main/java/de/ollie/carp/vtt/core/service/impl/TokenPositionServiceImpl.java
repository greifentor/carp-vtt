package de.ollie.carp.vtt.core.service.impl;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.carp.vtt.core.service.TokenPositionService;
import de.ollie.carp.vtt.core.service.model.event.TokenPositionUpdateEvent;
import de.ollie.carp.vtt.core.service.port.persistence.TokenUpdatePersistencePort;
import jakarta.inject.Named;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@Deprecated
@Named
@RequiredArgsConstructor
class TokenPositionServiceImpl implements TokenPositionService {

	private final TokenUpdatePersistencePort tokenUpdatePort;

	@Deprecated
	@Override
	public void delete(UUID tokenPositionId) {
		tokenUpdatePort.deleteTokenPosition(tokenPositionId);
	}

	@Deprecated
	@Override
	public void updateTokenPosition(TokenPositionUpdateEvent tokenPositionUpdateEvent) {
		ensure(tokenPositionUpdateEvent != null, "token position update event cannot be null!");
		tokenPositionUpdateEvent.setEventId(
			tokenUpdatePort.updateTokenPosition(
				tokenPositionUpdateEvent.getEventId(),
				tokenPositionUpdateEvent.getBattleMapPartyScenarioId(),
				tokenPositionUpdateEvent.getTokenId(),
				tokenPositionUpdateEvent.getFieldX(),
				tokenPositionUpdateEvent.getFieldY(),
				tokenPositionUpdateEvent.getCounter()
			)
		);
	}
}
