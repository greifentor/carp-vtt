package de.ollie.carp.vtt.persistence.jpa;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.carp.vtt.core.service.UuidService;
import de.ollie.carp.vtt.core.service.model.TokenMapData;
import de.ollie.carp.vtt.core.service.model.TokenMapPartyScenario;
import de.ollie.carp.vtt.core.service.port.persistence.TokenUpdatePersistencePort;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapPartyScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.PartyDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.ScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapDataDbo;
import de.ollie.carp.vtt.persistence.jpa.mapper.TokenDboMapper;
import de.ollie.carp.vtt.persistence.jpa.mapper.TokenMapDataDboMapper;
import de.ollie.carp.vtt.persistence.jpa.mapper.TokenMapPartyScenarioDboMapper;
import de.ollie.carp.vtt.persistence.jpa.repository.BattleMapDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.BattleMapPartyScenarioDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.PartyDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.ScenarioDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.TokenDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.TokenMapDataDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.TokenMapPartyScenarioDboRepository;
import jakarta.inject.Named;
import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
public class TokenUpdatePersistenceJpaAdapter implements TokenUpdatePersistencePort {

	private final BattleMapDboRepository battleMapDboRepository;
	private final BattleMapPartyScenarioDboRepository battleMapPartyScenarioDboRepository;
	private final PartyDboRepository partyDboRepository;
	private final ScenarioDboRepository scenarioDboRepository;
	private final TokenDboRepository tokenDboRepository;
	private final TokenDboMapper tokenDboMapper;
	private final TokenMapDataDboMapper tokenMapDataDboMapper;
	private final TokenMapDataDboRepository tokenMapDataDboRepository;
	private final TokenMapPartyScenarioDboRepository tokenMapPartyScenarioDboRepository;
	private final TokenMapPartyScenarioDboMapper tokenMapPartyScenarioDboMapper;

	private final UuidService uuidService;

	@Override
	public void deleteTokenPosition(UUID id) {
		tokenMapPartyScenarioDboRepository.deleteById(id);
	}

	@Override
	public List<TokenMapPartyScenario> findAll() {
		return tokenMapPartyScenarioDboMapper.toModels(tokenMapPartyScenarioDboRepository.findAll());
	}

	@Override
	public Optional<TokenMapData> findAllByMapPartyScenario(UUID battleMapId, UUID partyId, UUID scenarioId) {
		ensure(battleMapId != null, "battle map id cannot be null!");
		ensure(partyId != null, "party id cannot be null!");
		ensure(scenarioId != null, "scenario id cannot be null!");
		BattleMapDbo battleMapDbo = battleMapDboRepository
			.findById(battleMapId)
			.orElseThrow(() -> new NoSuchElementException("Map with id not found: " + battleMapId));
		PartyDbo partyDbo = partyDboRepository
			.findById(partyId)
			.orElseThrow(() -> new NoSuchElementException("Party with id not found: " + partyId));
		ScenarioDbo scenarioDbo = scenarioDboRepository
			.findById(scenarioId)
			.orElseThrow(() -> new NoSuchElementException("Scenario with id not found: " + scenarioId));
		Optional<TokenMapDataDbo> dbos = battleMapPartyScenarioDboRepository.findByBattleMapPartyScenario(
			battleMapDbo,
			partyDbo,
			scenarioDbo
		);
		return dbos.map(tokenMapDataDboMapper::toModel);
	}

	@Override
	public UUID updateTokenPosition(
		UUID tokenMapDataId,
		UUID battleMapPartyScenarioId,
		BigDecimal fieldX,
		BigDecimal fieldY,
		int counter
	) {
		ensure(battleMapPartyScenarioId != null, "battle map party scenario id can not be null!");
		ensure(fieldX != null, "fieldX can not be null!");
		ensure(fieldY != null, "fieldY can not be null!");
		ensure(tokenMapDataId != null, "token map data  id can not be null!");
		BattleMapPartyScenarioDbo battleMapPartyScenarioDbo = battleMapPartyScenarioDboRepository
			.findById(battleMapPartyScenarioId)
			.orElseThrow(() -> new NoSuchElementException("Battle Map with id not found: " + battleMapPartyScenarioId));
		System.out.println("tokenMapDataId -   " + tokenMapDataId);
		return tokenMapDataDboRepository
			.findById(tokenMapDataId)
			.map(tmps -> {
				System.out.println("read - " + tmps.getId());
				tmps.setFieldX(fieldX).setFieldY(fieldY);
				tokenMapDataDboRepository.save(tmps);
				return tokenMapDataId;
			})
			.orElseGet(() -> {
				TokenMapDataDbo tmps = new TokenMapDataDbo()
					.setId(tokenMapDataId)
					.setCounter(counter)
					.setFieldX(fieldX)
					.setFieldY(fieldY)
					.setBattleMapPartyScenario(battleMapPartyScenarioDbo);
				System.out.println("new -  " + tmps.getId());
				tokenMapDataDboRepository.save(tmps);
				return tmps.getId();
			});
	}
}
