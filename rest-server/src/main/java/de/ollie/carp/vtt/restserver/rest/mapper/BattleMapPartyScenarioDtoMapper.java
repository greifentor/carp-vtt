package de.ollie.carp.vtt.restserver.rest.mapper;

import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.rest.model.BattleMapPartyScenarioDto;
import jakarta.inject.Named;

@Named
public class BattleMapPartyScenarioDtoMapper {

	public BattleMapPartyScenarioDto map(BattleMapPartyScenario model) {
		BattleMapPartyScenarioDto dto = new BattleMapPartyScenarioDto();
		dto.setBattleMapId(model.getBattleMap().getId());
		dto.setId(model.getId());
		dto.setOwnerId(model.getOwner());
		dto.setPartyId(model.getParty().getId());
		dto.setScenarioId(model.getScenario().getId());
		return dto;
	}
}
