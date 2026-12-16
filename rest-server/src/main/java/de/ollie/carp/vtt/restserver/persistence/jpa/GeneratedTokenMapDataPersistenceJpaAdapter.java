package de.ollie.carp.vtt.restserver.persistence.jpa;

import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.Token;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.core.service.port.persistence.TokenMapDataPersistencePort;
import de.ollie.carp.vtt.restserver.persistence.jpa.mapper.BattleMapPartyScenarioDboMapper;
import de.ollie.carp.vtt.restserver.persistence.jpa.mapper.TokenMapDataDboMapper;
import de.ollie.carp.vtt.restserver.persistence.jpa.repository.TokenMapDataDboRepository;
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
abstract class GeneratedTokenMapDataPersistenceJpaAdapter implements TokenMapDataPersistencePort {

	@Inject
	protected TokenMapDataDboMapper mapper;

	@Inject
	protected TokenMapDataDboRepository repository;

	@Inject
	private BattleMapPartyScenarioDboMapper battleMapPartyScenarioDboMapper;

	@Override
	public TokenMapData create(
		BattleMapPartyScenario battleMapPartyScenario,
		Token token,
		int counter,
		BigDecimal fieldX,
		BigDecimal fieldY,
		boolean selected
	) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteById(UUID id) {
		repository.deleteById(id);
	}

	@Override
	public Optional<TokenMapData> findById(UUID id) {
		return repository.findById(id).map(mapper::toModel);
	}

	@Override
	public List<TokenMapData> findAllByBattleMapPartyScenario(BattleMapPartyScenario battleMapPartyScenario) {
		return mapper.toModels(
			repository.findAllByBattleMapPartyScenario(battleMapPartyScenarioDboMapper.toDbo(battleMapPartyScenario))
		);
	}

	@Override
	public List<TokenMapData> list() {
		return mapper.toModels(repository.findAll());
	}

	@Override
	public TokenMapData update(TokenMapData toSave) {
		return mapper.toModel(repository.save(mapper.toDbo(toSave)));
	}
}
