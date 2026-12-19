package de.ollie.carp.vtt.security;

import de.ollie.carp.vtt.security.config.RestAndSecurityConfiguration;
import de.ollie.carp.vtt.security.port.JwtService;
import jakarta.inject.Named;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
public class BearerTokenGenerator {

	private final JwtService jwtService;
	private final RestAndSecurityConfiguration configuration;

	public String create() {
		return jwtService.generateToken(
			configuration.getUserId(),
			configuration.getCommunicationValidityOffset(),
			configuration.getUserSecret()
		);
	}
}
