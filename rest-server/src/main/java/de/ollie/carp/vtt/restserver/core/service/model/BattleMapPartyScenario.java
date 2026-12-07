package de.ollie.carp.vtt.restserver.core.service.model;

import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import java.util.Optional;
import java.util.UUID;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
public interface BattleMapPartyScenario {
	BattleMap getBattleMap();
	Party getParty();
	Scenario getScenario();
	UUID getId();
	UUID getOwner();

	void setBattleMap(BattleMap battleMap);
	void setParty(Party party);
	void setScenario(Scenario scenario);
	void setId(UUID id);
	void setOwner(UUID owner);
}
