package de.ollie.carp.vtt.restclient.adapter;

import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.core.service.model.TokenMapData;
import de.ollie.carp.vtt.core.service.model.event.TokenPositionRemoveEvent;
import de.ollie.carp.vtt.core.service.model.event.TokenPositionUpdateEvent;
import de.ollie.carp.vtt.core.service.model.event.TokenUpdateEvent;
import de.ollie.carp.vtt.core.service.port.persistence.BattleMapPartyScenarioPersistencePort;
import de.ollie.carp.vtt.core.service.port.persistence.TokenMapDataPersistencePort;
import de.ollie.carp.vtt.core.service.port.web.TokenPositionWebPort;
import de.ollie.carp.vtt.restclient.TokenClient;
import de.ollie.carp.vtt.restclient.TokenPositionClient;
import de.ollie.carp.vtt.restclient.UnselectClient;
import jakarta.inject.Named;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
public class TokenPositionWebAdapter implements TokenPositionWebPort {

	private final BattleMapPartyScenarioPersistencePort battleMapPartyScenarioPersistencePort;
	private final TokenClient tokenClient;
	private final TokenMapDataPersistencePort tokenMapDataPersistencePort;
	private final TokenPositionClient tokenPositionClient;
	private final UnselectClient unselectClient;

	@Override
	public void pushTokenPositionRemove(TokenPositionRemoveEvent tokenPositionRemoveEvent) {
		tokenPositionClient.removeTokenPosition(tokenPositionRemoveEvent);
	}

	@Override
	public void pushTokenPositionUpdate(TokenPositionUpdateEvent tokenPositionUpdateEvent) {
		tokenPositionClient.updateTokenPosition(tokenPositionUpdateEvent);
	}

	@Override
	public void pushTokenUpdate(TokenUpdateEvent tokenUpdateEvent) {
		tokenClient.updateToken(tokenUpdateEvent);
	}

	@Override
	public void unselect(UUID battleMapId, UUID partyId, UUID scenarioId) {
		unselectClient.unselect(battleMapId, partyId, scenarioId);
	}

	@Override
	public void synchronizeTokenUpdates(SynchronizationObserver observer) {
		List<BattleMapPartyScenario> battleMapPartyScenarios = battleMapPartyScenarioPersistencePort.list();
		for (int i = 0, leni = battleMapPartyScenarios.size(); i < leni; i++) {
			BattleMapPartyScenario battleMapPartyScenario = battleMapPartyScenarios.get(i);
			TokenMapData tokenMapData = tokenMapDataPersistencePort
				.findById(battleMapPartyScenario.getId())
				.orElseThrow(() ->
					new NoSuchElementException("TokenMapData not found with id: " + battleMapPartyScenario.getId())
				);
			pushTokenPositionUpdate(
				new TokenPositionUpdateEvent(
					battleMapPartyScenario.getId(),
					tokenMapData.getToken(),
					battleMapPartyScenario,
					tokenMapData.getCounter(),
					tokenMapData.getFieldX(),
					tokenMapData.getFieldY(),
					tokenMapData.isSelected()
				)
			);
			if (observer != null) {
				observer.progress(i, leni - 1);
			}
		}
	}
}
