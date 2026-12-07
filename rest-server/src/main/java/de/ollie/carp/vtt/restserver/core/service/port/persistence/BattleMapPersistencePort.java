package de.ollie.carp.vtt.restserver.core.service.port.persistence;

import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import jakarta.inject.Named;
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
@Named
public interface BattleMapPersistencePort {
	BattleMap create(byte[] imageContent, String name, UUID owner);

	void deleteById(UUID id);

	Optional<BattleMap> findById(UUID id);

	List<BattleMap> list();

	BattleMap update(BattleMap toSave);
}
