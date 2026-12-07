package de.ollie.carp.vtt.restserver.persistence.jpa;

import de.ollie.carp.vtt.core.shared.model.OwnerProvider;
import de.ollie.carp.vtt.core.shared.model.TokenInfoProvider;
import de.ollie.carp.vtt.core.shared.model.TokenSize;
import de.ollie.carp.vtt.restserver.core.service.model.Token;
import de.ollie.carp.vtt.restserver.core.service.port.persistence.TokenPersistencePort;
import de.ollie.carp.vtt.restserver.persistence.jpa.mapper.TokenDboMapper;
import de.ollie.carp.vtt.restserver.persistence.jpa.repository.TokenDboRepository;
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
class TokenPersistenceJpaAdapter implements TokenPersistencePort {

	private final TokenDboMapper mapper;
	private final TokenDboRepository repository;

	@Override
	public Token create(byte[] image, String name, UUID owner, TokenSize tokenSize) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteById(UUID id) {
		repository.deleteById(id);
	}

	@Override
	public Optional<Token> findById(UUID id) {
		return repository.findById(id).map(mapper::toModel);
	}

	@Override
	public List<Token> list() {
		return mapper.toModels(repository.findAllOrdered());
	}

	@Override
	public Token update(Token toSave) {
		return mapper.toModel(repository.save(mapper.toDbo(toSave)));
	}
}
