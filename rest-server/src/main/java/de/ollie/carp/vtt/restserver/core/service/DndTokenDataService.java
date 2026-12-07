package de.ollie.carp.vtt.restserver.core.service;

import de.ollie.carp.vtt.restserver.core.service.model.DndTokenData;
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
public interface DndTokenDataService {
	DndTokenData createDndTokenData(int maxHitPoints);

	void deleteDndTokenData(UUID id);

	Optional<DndTokenData> findById(UUID id);

	List<DndTokenData> listDndTokenDatas();

	DndTokenData updateDndTokenData(DndTokenData toSave);
}
