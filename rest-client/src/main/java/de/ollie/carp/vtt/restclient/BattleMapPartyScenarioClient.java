package de.ollie.carp.vtt.restclient;

import de.ollie.carp.vtt.core.service.exception.UploadException;
import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restclient.api.BattleMapPartyScenarioApi;
import de.ollie.carp.vtt.restclient.mapper.BattleMapPartyScenarioDtoMapper;
import de.ollie.carp.vtt.restclient.model.BattleMapPartyScenarioDto;
import de.ollie.carp.vtt.security.BearerTokenGenerator;
import de.ollie.carp.vtt.security.config.RestAndSecurityConfiguration;
import jakarta.inject.Named;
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
public class BattleMapPartyScenarioClient {

	private final BearerTokenGenerator bearerTokenGenerator;
	private final RestAndSecurityConfiguration restClientConfiguration;
	private final BattleMapPartyScenarioDtoMapper mapper;

	public void updateBattleMapPartyScenario(BattleMapPartyScenario model) {
		BattleMapPartyScenarioApi api = getApiClient();
		BattleMapPartyScenarioDto dto = mapper.map(model);
		try {
			ApiResponse<BattleMapPartyScenarioDto> response = api.updateBattleMapPartyScenarioWithHttpInfo(dto);
			if (response.getStatusCode() / 100 != 2) {
				throw new UploadException("API access denied with code: " + response.getStatusCode());
			}
		} catch (ApiException ae) {
			throw new UploadException("battleMapPartyScenario upload error: " + ae.getMessage());
		}
	}

	private BattleMapPartyScenarioApi getApiClient() {
		ApiClient client = new ApiClient();
		client.setBasePath(restClientConfiguration.getBaseUrl());
		client.setBearerToken(bearerTokenGenerator.create());
		return new BattleMapPartyScenarioApi(client);
	}

	public void removeBattleMapPartyScenario(UUID idToDelete) {
		try {
			BattleMapPartyScenarioApi api = getApiClient();
			api.removeBattleMapPartyScenario(idToDelete);
		} catch (ApiException ae) {
			throw new UploadException("battleMapPartyScenario upload error: " + ae.getMessage());
		}
	}
}
