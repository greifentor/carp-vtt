package de.ollie.carp.vtt.core.service.port.persistence;

import de.ollie.carp.vtt.core.service.model.TokenMapData;
import de.ollie.carp.vtt.core.service.model.TokenMapPartyScenario;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TokenUpdatePersistencePort {
	void deleteTokenPosition(UUID id);

	List<TokenMapPartyScenario> findAll();

	Optional<TokenMapData> findAllByMapPartyScenario(UUID mapId, UUID partyId, UUID scenarioId);

	UUID updateTokenPosition(
		UUID tokenMapDataId,
		UUID battleMapPartyScenarioId,
		BigDecimal fieldX,
		BigDecimal fieldY,
		int counter
	);
}
