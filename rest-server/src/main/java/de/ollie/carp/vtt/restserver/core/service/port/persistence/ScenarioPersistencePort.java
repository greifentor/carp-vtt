package de.ollie.carp.vtt.restserver.core.service.port.persistence;

import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
import de.ollie.carp.vtt.restserver.core.service.model.Scenario;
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
public interface ScenarioPersistencePort {
	Scenario create(String name, UUID owner);

	void deleteById(UUID id);

	Optional<Scenario> findById(UUID id);

	List<Scenario> list();

	Scenario update(Scenario toSave);
}
