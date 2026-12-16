package de.ollie.carp.vtt.restserver.rest;

import de.ollie.carp.vtt.restserver.core.service.TokenMapDataService;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.rest.api.UnselectApi;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UnselectRestController implements UnselectApi {

	private final TokenMapDataService tokenMapDataService;

	@Override
	public ResponseEntity<Void> unselect(UUID battleMapPartyScenarioId) {
		Optional<TokenMapData> tokenMapData = tokenMapDataService.findById(battleMapPartyScenarioId);
		if (tokenMapData.isPresent()) {
			tokenMapData.ifPresent(tmd -> {
				tmd.setSelected(false);
				tokenMapDataService.updateTokenMapData(tmd);
			});
		}
		return ResponseEntity.accepted().build();
	}
}
