package de.ollie.carp.vtt.restserver.core.service.impl;

import de.ollie.carp.vtt.restserver.core.service.model.User;
import jakarta.inject.Named;
import java.util.NoSuchElementException;
import java.util.UUID;

@Named
class UserServiceImpl extends GeneratedUserServiceImpl {

	@Override
	public String getSecretById(UUID userId) {
		return userPersistencePort
			.findById(userId)
			.map(User::getKey)
			.orElseThrow(() -> new NoSuchElementException("No User found with id: " + userId));
	}
}
