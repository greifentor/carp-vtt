package de.ollie.carp.vtt.restserver.rest;

import de.ollie.carp.vtt.restserver.core.service.BattleMapPartyScenarioService;
import de.ollie.carp.vtt.restserver.core.service.TokenMapDataService;
import de.ollie.carp.vtt.restserver.core.service.TokenService;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapDataImpl;
import de.ollie.carp.vtt.restserver.rest.api.TokenPositionApi;
import de.ollie.carp.vtt.restserver.rest.mapper.TokenMapDataDtoMapper;
import de.ollie.carp.vtt.restserver.rest.model.TokenMapDataDto;
import jakarta.validation.Valid;
import java.util.NoSuchElementException;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TokenPositionRestController implements TokenPositionApi {

	private final BattleMapPartyScenarioService battleMapPartyScenarioService;
	private final TokenService tokenService;
	private final TokenMapDataDtoMapper tokenMapDataDtoMapper;
	private final TokenMapDataService tokenMapDataService;

	@Override
	public ResponseEntity<Void> deleteTokenPosition(UUID id) {
		tokenMapDataService.deleteTokenMapData(id);
		return ResponseEntity.ok().build();
	}

	@Override
	public ResponseEntity<TokenMapDataDto> updateTokenPosition(@Valid TokenMapDataDto tokenMapDataDto) {
		TokenMapData model = new TokenMapDataImpl();
		model.setBattleMapPartyScenario(
			battleMapPartyScenarioService
				.findById(tokenMapDataDto.getBattleMapPartyScenarioId())
				.orElseThrow(() -> createException("BattleMapPartyScenario", tokenMapDataDto.getBattleMapPartyScenarioId()))
		);
		model.setToken(
			tokenService
				.findById(tokenMapDataDto.getTokenId())
				.orElseThrow(() -> createException("Token", tokenMapDataDto.getTokenId()))
		);
		model.setCounter(tokenMapDataDto.getCounter());
		model.setFieldX(tokenMapDataDto.getFieldX());
		model.setFieldY(tokenMapDataDto.getFieldY());
		model.setSelected(tokenMapDataDto.isSelected());
		TokenMapData saved = tokenMapDataService.updateTokenMapData(model);
		return ResponseEntity.ok(tokenMapDataDtoMapper.toDto(saved));
	}

	private NoSuchElementException createException(String elementName, UUID id) {
		return new NoSuchElementException("No " + elementName + " found with id: " + id);
	}
}
