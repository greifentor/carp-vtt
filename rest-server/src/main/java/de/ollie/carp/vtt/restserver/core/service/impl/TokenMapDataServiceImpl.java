package de.ollie.carp.vtt.restserver.core.service.impl;

import de.ollie.carp.vtt.restserver.core.service.BattleMapPartyScenarioService;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import jakarta.inject.Named;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
class TokenMapDataServiceImpl extends GeneratedTokenMapDataServiceImpl {

	private final BattleMapPartyScenarioService battleMapPartyScenarioService;

	@Override
	public Optional<TokenMapData> findByTokenAndBattleMapAndPartyAndScenario(
		UUID tokenId,
		UUID battleMapPartyScenarioId
	) {
		BattleMapPartyScenario battleMapPartyScenario = battleMapPartyScenarioService.getByBattleMapAndPartyAndScenarioOrThrowException(
			battleMapPartyScenarioId
		);
		return tokenMapDataPersistencePort
			.findAllByBattleMapPartyScenario(battleMapPartyScenario)
			.stream()
			.filter(bmps -> bmps.getToken().getId().equals(tokenId))
			.findFirst();
	}

	@Override
	public TokenMapData getSelectedToken(BattleMapPartyScenario battleMapPartyScenario) {
		return tokenMapDataPersistencePort
			.findAllByBattleMapPartyScenario(battleMapPartyScenario)
			.stream()
			.filter(TokenMapData::isSelected)
			.findFirst()
			.orElse(null);
	}
}
