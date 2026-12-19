package de.ollie.carp.vtt.core.service.impl;

import de.ollie.carp.vtt.core.service.BattleMapPartyScenarioService;
import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.core.service.model.Party;
import de.ollie.carp.vtt.core.service.model.Scenario;
import de.ollie.carp.vtt.core.service.model.TokenMapData;
import de.ollie.carp.vtt.core.service.port.persistence.BattleMapPartyScenarioPersistencePort;
import de.ollie.carp.vtt.core.service.port.web.BattleMapPartyScenarioWebPort;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;
import java.util.Optional;
import java.util.UUID;
import lombok.Generated;
import org.springframework.transaction.annotation.Transactional;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
abstract class GeneratedBattleMapPartyScenarioServiceImpl implements BattleMapPartyScenarioService {

	@Inject
	protected BattleMapPartyScenarioPersistencePort battleMapPartyScenarioPersistencePort;

	@Inject
	protected BattleMapPartyScenarioWebPort battleMapPartyScenarioWebPort;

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

	@Override
	public void pushBattleMapPartyScenario(BattleMapPartyScenario toPush) {
		battleMapPartyScenarioWebPort.pushBattleMapPartyScenario(toPush);
	}

	@Override
	public void pushDeleteBattleMapPartyScenario(UUID idToDelete) {
		battleMapPartyScenarioWebPort.deleteBattleMapPartyScenario(idToDelete);
	}

	@Override
	@Transactional
	public void updateAndPushBattleMapPartyScenario(BattleMapPartyScenario toSave) {
		battleMapPartyScenarioWebPort.pushBattleMapPartyScenario(toSave);
		battleMapPartyScenarioPersistencePort.update(toSave);
	}

	@Override
	@Transactional
	public void deleteAndPushDeleteBattleMapPartyScenario(UUID idToDelete) {
		battleMapPartyScenarioWebPort.deleteBattleMapPartyScenario(idToDelete);
		battleMapPartyScenarioPersistencePort.deleteById(idToDelete);
	}
}
