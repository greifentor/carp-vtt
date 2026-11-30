package de.ollie.carp.vtt.persistence.jpa.repository;

import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.PartyDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.ScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapPartyScenarioDbo;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.repository.CrudRepository;

@Deprecated
public interface TokenMapPartyScenarioDboRepository extends CrudRepository<TokenMapPartyScenarioDbo, UUID> {
	@Deprecated
	List<TokenMapPartyScenarioDbo> findAllByAndBattleMapAndPartyAndScenario(
		BattleMapDbo battleMap,
		PartyDbo party,
		ScenarioDbo scenario
	);

	@Deprecated
	Optional<TokenMapPartyScenarioDbo> findByTokenAndBattleMapAndPartyAndScenario(
		TokenDbo token,
		BattleMapDbo battleMap,
		PartyDbo party,
		ScenarioDbo scenario
	);
}
