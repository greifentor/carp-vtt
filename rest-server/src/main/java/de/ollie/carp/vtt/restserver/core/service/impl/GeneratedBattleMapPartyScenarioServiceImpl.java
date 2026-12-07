package de.ollie.carp.vtt.restserver.core.service.impl;

import de.ollie.carp.vtt.restserver.core.service.BattleMapPartyScenarioService;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.Party;
import de.ollie.carp.vtt.restserver.core.service.model.Scenario;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.core.service.port.persistence.BattleMapPartyScenarioPersistencePort;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.Optional;
import java.util.UUID;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
abstract class GeneratedBattleMapPartyScenarioServiceImpl implements BattleMapPartyScenarioService {

	@Inject
	protected BattleMapPartyScenarioPersistencePort battleMapPartyScenarioPersistencePort;

	@Override
	public BattleMapPartyScenario createBattleMapPartyScenario(
		BattleMap battleMap,
		Party party,
		Scenario scenario,
		UUID owner
	) {
		return battleMapPartyScenarioPersistencePort.create(battleMap, party, scenario, owner);
	}

	@Override
	public void deleteBattleMapPartyScenario(UUID id) {
		battleMapPartyScenarioPersistencePort.deleteById(id);
	}

	@Override
	public Optional<BattleMapPartyScenario> findById(UUID id) {
		return battleMapPartyScenarioPersistencePort.findById(id);
	}

	@Override
	public List<BattleMapPartyScenario> listBattleMapPartyScenarios() {
		return battleMapPartyScenarioPersistencePort.list();
	}

	@Override
	public BattleMapPartyScenario updateBattleMapPartyScenario(BattleMapPartyScenario toSave) {
		return battleMapPartyScenarioPersistencePort.update(toSave);
	}
}
