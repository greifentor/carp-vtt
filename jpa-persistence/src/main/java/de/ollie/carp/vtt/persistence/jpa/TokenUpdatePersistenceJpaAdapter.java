package de.ollie.carp.vtt.persistence.jpa;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.carp.vtt.core.service.UuidService;
import de.ollie.carp.vtt.core.service.model.CoordinatesInfoProvider;
import de.ollie.carp.vtt.core.service.model.TokenMapData;
import de.ollie.carp.vtt.core.service.model.TokenMapDataImpl;
import de.ollie.carp.vtt.core.service.model.TokenMapPartyScenario;
import de.ollie.carp.vtt.core.service.port.persistence.TokenUpdatePersistencePort;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapPartyScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.PartyDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.ScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapDataDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapPartyScenarioDbo;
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
import java.util.List;
import java.util.NoSuchElementException;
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
	public List<TokenMapData> findAllByMapPartyScenario(UUID battleMapId, UUID partyId, UUID scenarioId) {
		ensure(battleMapId != null, "battle map id cannot be null!");
		ensure(partyId != null, "party id cannot be null!");
		ensure(scenarioId != null, "scenario id cannot be null!");
		BattleMapDbo mapDbo = battleMapDboRepository
			.findById(battleMapId)
			.orElseThrow(() -> new NoSuchElementException("Map with id not found: " + battleMapId));
		PartyDbo partyDbo = partyDboRepository
			.findById(partyId)
			.orElseThrow(() -> new NoSuchElementException("Party with id not found: " + partyId));
		ScenarioDbo scenarioDbo = scenarioDboRepository
			.findById(scenarioId)
			.orElseThrow(() -> new NoSuchElementException("Scenario with id not found: " + scenarioId));
		List<TokenMapDataDbo> dbos = battleMapPartyScenarioDboRepository.findAllByAndBattleMapPartyScenario(
			mapDbo,
			partyDbo,
			scenarioDbo
		);
		return map(dbos);
	}

	private List<TokenMapData> map(List<TokenMapPartyScenarioDbo> dbos) {
		return dbos
			.stream()
			.map(dbo -> {
				TokenMapData tokenMapData = new TokenMapDataImpl();
				tokenMapData.setFieldX(dbo.getFieldX());
				tokenMapData.setFieldY(dbo.getFieldY());
				tokenMapData.setCounter(dbo.getCounter());
				tokenMapData.setId(dbo.getId());
				tokenMapData.setToken(tokenDboMapper.toModel(dbo.getToken()));
				return tokenMapData;
			})
			.map(impl -> impl)
			.toList();
	}

	@Override
	public UUID updateTokenPosition(
		UUID id,
		UUID tokenId,
		UUID battleMapPartyScenarioId,
		CoordinatesInfoProvider coordinates,
		int counter
	) {
		ensure(battleMapPartyScenarioId != null, "battle map party scenario id can not be null!");
		ensure(coordinates != null, "coordinates can not be null!");
		ensure(id != null, "id can not be null!");
		ensure(tokenId != null, "token id can not be null!");
		BattleMapPartyScenarioDbo battleMapPartyScenarioDbo = battleMapPartyScenarioDboRepository
			.findById(battleMapPartyScenarioId)
			.orElseThrow(() -> new NoSuchElementException("Battle Map with id not found: " + battleMapPartyScenarioId));
		TokenDbo tokenDbo = tokenDboRepository
			.findById(tokenId)
			.orElseThrow(() -> new NoSuchElementException("Token with id not found: " + tokenId));
		System.out.println("id -   " + id);
		return tokenMapDataDboRepository
			.findById(id)
			.map(tmps -> {
				System.out.println("read - " + tmps.getId());
				tmps.setFieldX(coordinates.getFieldX()).setFieldY(coordinates.getFieldY());
				tokenMapDataDboRepository.save(tmps);
				return id;
			})
			.orElseGet(() -> {
				TokenMapDataDbo tmps = new TokenMapDataDbo()
					.setId(id)
					.setCounter(counter)
					.setFieldX(coordinates.getFieldX())
					.setFieldY(coordinates.getFieldY())
					.setBattleMapPartyScenario(battleMapPartyScenarioDbo);
				System.out.println("new -  " + tmps.getId());
				tokenMapDataDboRepository.save(tmps);
				return id;
			});
	}
}
