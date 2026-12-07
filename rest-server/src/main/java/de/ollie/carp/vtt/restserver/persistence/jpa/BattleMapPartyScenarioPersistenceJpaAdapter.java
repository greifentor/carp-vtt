package de.ollie.carp.vtt.restserver.persistence.jpa;

import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import de.ollie.carp.vtt.restserver.core.service.model.Party;
import de.ollie.carp.vtt.restserver.core.service.model.Scenario;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import jakarta.inject.Named;
import java.util.Optional;

@Named
class BattleMapPartyScenarioPersistenceJpaAdapter extends GeneratedBattleMapPartyScenarioPersistenceJpaAdapter {

	@Override
	public Optional<TokenMapData> findByBattleMapAndPartyAndScenario(
		BattleMap battleMap,
		Party party,
		Scenario scenario
	) {
		return null;
	}
}
