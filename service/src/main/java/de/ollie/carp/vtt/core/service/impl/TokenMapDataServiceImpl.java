package de.ollie.carp.vtt.core.service.impl;

import de.ollie.carp.vtt.core.service.model.TokenMapData;
import jakarta.inject.Named;
import java.util.Optional;
import java.util.UUID;

@Named
class TokenMapDataServiceImpl extends GeneratedTokenMapDataServiceImpl {

	@Override
	public Optional<TokenMapData> findByTokenAndBattleMapAndPartyAndScenario(UUID token, UUID battleMapPartyScenario) {
		return null;
	}
}
