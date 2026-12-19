package de.ollie.carp.vtt.restclient;

import de.ollie.carp.vtt.core.service.exception.UploadException;
import de.ollie.carp.vtt.restclient.api.UnselectApi;
import de.ollie.carp.vtt.security.BearerTokenGenerator;
import de.ollie.carp.vtt.security.config.RestAndSecurityConfiguration;
import jakarta.inject.Named;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
public class UnselectClient {

	private final BearerTokenGenerator bearerTokenGenerator;
	private final RestAndSecurityConfiguration restClientConfiguration;

	public void unselect(UUID battleMapPartyScenarioId) {
		ApiClient client = new ApiClient();
		client.setBasePath(restClientConfiguration.getBaseUrl());
		client.setBearerToken(bearerTokenGenerator.create());
		UnselectApi api = new UnselectApi(client);
		try {
			api.unselect(battleMapPartyScenarioId);
		} catch (ApiException ae) {
			throw new UploadException("unselect error: " + ae.getMessage());
		}
	}
}
