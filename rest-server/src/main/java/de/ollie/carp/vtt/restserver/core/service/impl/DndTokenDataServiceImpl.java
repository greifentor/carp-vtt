package de.ollie.carp.vtt.restserver.core.service.impl;

import de.ollie.carp.vtt.restserver.core.service.DndTokenDataService;
import de.ollie.carp.vtt.restserver.core.service.model.DndTokenData;
import de.ollie.carp.vtt.restserver.core.service.port.persistence.DndTokenDataPersistencePort;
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
class DndTokenDataServiceImpl implements DndTokenDataService {

	private final DndTokenDataPersistencePort dndTokenDataPersistencePort;

	@Override
	public DndTokenData createDndTokenData(int maxHitPoints) {
		return dndTokenDataPersistencePort.create(maxHitPoints);
	}

	@Override
	public void deleteDndTokenData(UUID id) {
		dndTokenDataPersistencePort.deleteById(id);
	}

	@Override
	public Optional<DndTokenData> findById(UUID id) {
		return dndTokenDataPersistencePort.findById(id);
	}

	@Override
	public List<DndTokenData> listDndTokenDatas() {
		return dndTokenDataPersistencePort.list();
	}

	@Override
	public DndTokenData updateDndTokenData(DndTokenData toSave) {
		return dndTokenDataPersistencePort.update(toSave);
	}
}
