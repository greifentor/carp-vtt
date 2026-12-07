package de.ollie.carp.vtt.restserver.persistence.jpa;

import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import de.ollie.carp.vtt.restserver.core.service.port.persistence.BattleMapPersistencePort;
import de.ollie.carp.vtt.restserver.persistence.jpa.mapper.BattleMapDboMapper;
import de.ollie.carp.vtt.restserver.persistence.jpa.repository.BattleMapDboRepository;
import jakarta.inject.Named;
import java.util.List;
import java.util.Optional;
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
class BattleMapPersistenceJpaAdapter implements BattleMapPersistencePort {

	private final BattleMapDboMapper mapper;
	private final BattleMapDboRepository repository;

	@Override
	public BattleMap create(byte[] imageContent, String name, UUID owner) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteById(UUID id) {
		repository.deleteById(id);
	}

	@Override
	public Optional<BattleMap> findById(UUID id) {
		return repository.findById(id).map(mapper::toModel);
	}

	@Override
	public List<BattleMap> list() {
		return mapper.toModels(repository.findAllOrdered());
	}

	@Override
	public BattleMap update(BattleMap toSave) {
		return mapper.toModel(repository.save(mapper.toDbo(toSave)));
	}
}
