package de.ollie.carp.vtt.persistence.jpa.repository;

import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapPartyScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.PartyDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.ScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapDataDbo;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Repository
public interface BattleMapPartyScenarioDboRepository extends JpaRepository<BattleMapPartyScenarioDbo, UUID> {
	@Query("SELECT dbo FROM BattleMapPartyScenarioDbo dbo")
	List<BattleMapPartyScenarioDbo> findAllOrdered();

	Optional<TokenMapDataDbo> findByBattleMapAndPartyAndScenario(
		BattleMapDbo battleMap,
		PartyDbo party,
		ScenarioDbo scenario
	);
}
