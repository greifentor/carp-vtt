package de.ollie.carp.vtt.restserver.rest;

import de.ollie.carp.vtt.restserver.core.service.model.Party;
import de.ollie.carp.vtt.restserver.rest.api.PartyApi;
import de.ollie.carp.vtt.restserver.rest.mapper.PartyDtoMapper;
import de.ollie.carp.vtt.restserver.rest.model.PartyDto;
import de.ollie.carp.vtt.security.annotation.WithRights;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class PartyRestController implements PartyApi {

	static final String MANAGE_PRIVATE = "MANAGE_PRIVATE";
	static final String MANAGE_PUBLIC = "MANAGE_PUBLIC";

	private final PartyDtoMapper dtoMapper;
	private final de.ollie.carp.vtt.restserver.core.service.PartyService service;

	@Override
	@WithRights({ "MANAGE_PRIVATE", "MANAGE_PUBLIC" })
	public ResponseEntity<PartyDto> updateParty(PartyDto dto) {
		checkRights(dto.getOwner());
		service.findById(dto.getId()).ifPresent(persisted -> checkRights(persisted.getOwner()));
		Party model = dtoMapper.toModel(dto);
		model = service.updateParty(model);
		return ResponseEntity.ofNullable(dtoMapper.toDto(model));
	}

	@Override
	@WithRights({ "MANAGE_PRIVATE", "MANAGE_PUBLIC" })
	public ResponseEntity<Void> removeParty(UUID idtoDelete) {
		Party toDelete = service
			.findById(idtoDelete)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No scenario found with id: " + idtoDelete));
		checkRights(toDelete.getOwner());
		service.deleteParty(idtoDelete);
		return ResponseEntity.accepted().build();
	}

	private void checkRights(UUID owner) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (!hasManagePrivateRight(authentication, owner) && !hasManagePublicRight(authentication, owner)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Forbidden");
		}
	}

	private boolean hasManagePrivateRight(Authentication authentication, UUID owner) {
		return (
			(owner != null) &&
			owner.toString().equalsIgnoreCase(authentication.getName()) &&
			hasAuthority(authentication, MANAGE_PRIVATE)
		);
	}

	private boolean hasManagePublicRight(Authentication authentication, UUID owner) {
		return (owner == null) && hasAuthority(authentication, MANAGE_PUBLIC);
	}

	private boolean hasAuthority(Authentication authentication, String authority) {
		return authentication
			.getAuthorities()
			.stream()
			.map(GrantedAuthority::getAuthority)
			.anyMatch(a -> a.startsWith(authority));
	}
}
