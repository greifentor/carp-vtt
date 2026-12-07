package de.ollie.carp.vtt.restserver.persistence.jpa.mapper;

import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenarioImpl;
import de.ollie.carp.vtt.restserver.persistence.jpa.dbo.BattleMapPartyScenarioDbo;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.ObjectFactory;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Mapper(componentModel = "spring", uses = { BattleMapDboMapper.class, PartyDboMapper.class, ScenarioDboMapper.class })
public interface BattleMapPartyScenarioDboMapper {
	BattleMapPartyScenario toModel(BattleMapPartyScenarioDbo dbo);

	List<BattleMapPartyScenario> toModels(List<BattleMapPartyScenarioDbo> dbo);

	BattleMapPartyScenarioDbo toDbo(BattleMapPartyScenario model);

	List<BattleMapPartyScenarioDbo> toDbos(List<BattleMapPartyScenario> models);

	@ObjectFactory
	default BattleMapPartyScenario createBattleMapPartyScenario() {
		return new BattleMapPartyScenarioImpl();
	}
}
