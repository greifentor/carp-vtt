package de.ollie.carp.vtt.restserver.core.service.impl;

import de.ollie.carp.vtt.core.shared.model.TokenInfoProvider;
import de.ollie.carp.vtt.restserver.core.service.TokenMapDataService;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.Token;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.core.service.port.persistence.TokenMapDataPersistencePort;
import jakarta.inject.Inject;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.Generated;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Generated
abstract class GeneratedTokenMapDataServiceImpl implements TokenMapDataService {

	@Inject
	protected TokenMapDataPersistencePort tokenMapDataPersistencePort;

	@Override
	public TokenMapData createTokenMapData(
		BattleMapPartyScenario battleMapPartyScenario,
		Token token,
		int counter,
		BigDecimal fieldX,
		BigDecimal fieldY,
		boolean selected
	) {
		return tokenMapDataPersistencePort.create(battleMapPartyScenario, token, counter, fieldX, fieldY, selected);
	}

	@Override
	public void deleteTokenMapData(UUID id) {
		tokenMapDataPersistencePort.deleteById(id);
	}

	@Override
	public Optional<TokenMapData> findById(UUID id) {
		return tokenMapDataPersistencePort.findById(id);
	}

	@Override
	public List<TokenMapData> findAllByBattleMapPartyScenario(BattleMapPartyScenario battleMapPartyScenario) {
		return tokenMapDataPersistencePort.findAllByBattleMapPartyScenario(battleMapPartyScenario);
	}

	@Override
	public List<TokenMapData> listTokenMapDatas() {
		return tokenMapDataPersistencePort.list();
	}

	@Override
	public TokenMapData updateTokenMapData(TokenMapData toSave) {
		return tokenMapDataPersistencePort.update(toSave);
	}
}
