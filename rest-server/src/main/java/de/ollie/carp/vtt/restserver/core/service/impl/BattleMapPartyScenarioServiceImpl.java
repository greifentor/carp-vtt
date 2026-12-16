package de.ollie.carp.vtt.restserver.core.service.impl;

import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.Party;
import de.ollie.carp.vtt.restserver.core.service.model.Scenario;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import jakarta.inject.Named;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Named
class BattleMapPartyScenarioServiceImpl extends GeneratedBattleMapPartyScenarioServiceImpl {

	@Override
	public Optional<TokenMapData> findByBattleMapAndPartyAndScenario(
		BattleMap battleMap,
		Party party,
		Scenario scenario
	) {
		return null;
	}

	@Override
	public BattleMapPartyScenario getByBattleMapAndPartyAndScenarioOrThrowException(UUID battleMapPartyScenarioId) {
		return battleMapPartyScenarioPersistencePort
			.findById(battleMapPartyScenarioId)
			.orElseThrow(() ->
				new NoSuchElementException("No battleMapPartyScenario found with id: " + battleMapPartyScenarioId)
			);
	}
}
