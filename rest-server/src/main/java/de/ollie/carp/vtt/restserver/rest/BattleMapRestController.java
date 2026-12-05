package de.ollie.carp.vtt.restserver.rest;

import de.ollie.carp.vtt.restserver.core.service.BattleMapService;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import de.ollie.carp.vtt.restserver.rest.api.BattleMapApi;
import de.ollie.carp.vtt.restserver.rest.mapper.BattleMapDtoMapper;
import de.ollie.carp.vtt.restserver.rest.model.BattleMapDto;
import jakarta.validation.Valid;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class BattleMapRestController implements BattleMapApi {

	private final BattleMapDtoMapper battleMapDtoMapper;
	private final BattleMapService battleMapService;

	@Override
	public ResponseEntity<BattleMapDto> updateBattleMap(@Valid BattleMapDto battleMapDto) {
		BattleMap battleMap = battleMapDtoMapper.toModel(battleMapDto);
		battleMap = battleMapService.updateBattleMap(battleMap);
		return ResponseEntity.ofNullable(battleMapDtoMapper.toDto(battleMap));
	}

	@Override
	public ResponseEntity<Void> removeBattleMap(UUID id) {
		// BattleMap battleMap = battleMapService
		// .findById(id).orElse(null);
		// if (battleMap == null) {
		// return ResponseEntity.notFound().build();
		// }
		try {
			battleMapService.deleteBattleMap(id);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
}
