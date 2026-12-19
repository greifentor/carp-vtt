package de.ollie.carp.vtt.restclient.mapper;

import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restclient.model.BattleMapPartyScenarioDto;
import jakarta.inject.Named;

@Named
public class BattleMapPartyScenarioDtoMapper {

	public BattleMapPartyScenarioDto map(BattleMapPartyScenario model) {
		return new BattleMapPartyScenarioDto()
			.battleMapId(model.getBattleMap().getId())
			.id(model.getId())
			.ownerId(model.getOwner())
			.partyId(model.getParty().getId())
			.scenarioId(model.getScenario().getId());
	}
}
