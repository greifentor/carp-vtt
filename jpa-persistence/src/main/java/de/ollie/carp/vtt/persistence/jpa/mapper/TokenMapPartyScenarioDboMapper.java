package de.ollie.carp.vtt.persistence.jpa.mapper;

import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.core.service.model.BattleMapImpl;
import de.ollie.carp.vtt.core.service.model.Party;
import de.ollie.carp.vtt.core.service.model.PartyImpl;
import de.ollie.carp.vtt.core.service.model.Scenario;
import de.ollie.carp.vtt.core.service.model.ScenarioImpl;
import de.ollie.carp.vtt.core.service.model.Token;
import de.ollie.carp.vtt.core.service.model.TokenImpl;
import de.ollie.carp.vtt.core.service.model.TokenMapPartyScenario;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapPartyScenarioDbo;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.ObjectFactory;

@Deprecated
@Mapper(componentModel = "spring")
public interface TokenMapPartyScenarioDboMapper {
	@Deprecated
	TokenMapPartyScenario toModel(TokenMapPartyScenarioDbo dbo);

	@Deprecated
	List<TokenMapPartyScenario> toModels(Iterable<TokenMapPartyScenarioDbo> dbo);

	@Deprecated
	TokenMapPartyScenarioDbo toDbo(TokenMapPartyScenario model);

	@Deprecated
	List<TokenMapPartyScenarioDbo> toDbos(List<TokenMapPartyScenario> models);

	@Deprecated
	@ObjectFactory
	default BattleMap createBattleMap() {
		return new BattleMapImpl();
	}

	@Deprecated
	@ObjectFactory
	default Party createParty() {
		return new PartyImpl();
	}

	@Deprecated
	@ObjectFactory
	default Scenario createScenario() {
		return new ScenarioImpl();
	}

	@Deprecated
	@ObjectFactory
	default Token createToken() {
		return new TokenImpl();
	}
}
