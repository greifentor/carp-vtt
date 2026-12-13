package de.ollie.carp.vtt.restserver.persistence.jpa;

import jakarta.inject.Named;
import java.util.UUID;

@Named
class UserPersistenceJpaAdapter extends GeneratedUserPersistenceJpaAdapter {

	@Override
	public String getSecretById(UUID userId) {
		return null;
	}
}
