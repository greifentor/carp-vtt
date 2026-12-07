package de.ollie.carp.vtt.restserver.core.service.model;

import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import java.util.Optional;
import java.util.UUID;
import lombok.Data;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Data
@Generated
public class BattleMapPartyScenarioImpl implements BattleMapPartyScenario {

	private BattleMap battleMap;
	private Party party;
	private Scenario scenario;
	private UUID id;
	private UUID owner;
}
