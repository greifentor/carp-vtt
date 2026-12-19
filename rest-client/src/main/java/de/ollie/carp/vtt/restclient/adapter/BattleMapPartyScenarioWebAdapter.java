package de.ollie.carp.vtt.restclient.adapter;

import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.core.service.port.web.BattleMapPartyScenarioWebPort;
import de.ollie.carp.vtt.restclient.BattleMapPartyScenarioClient;
import jakarta.inject.Named;
import java.util.UUID;
import lombok.Generated;
import lombok.RequiredArgsConstructor;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
@Named
@RequiredArgsConstructor
public class BattleMapPartyScenarioWebAdapter implements BattleMapPartyScenarioWebPort {

	private final BattleMapPartyScenarioClient client;

	@Override
	public void pushBattleMapPartyScenario(BattleMapPartyScenario toPush) {
		client.updateBattleMapPartyScenario(toPush);
	}

	@Override
	public void deleteBattleMapPartyScenario(UUID idToDelete) {
		client.removeBattleMapPartyScenario(idToDelete);
	}
}
