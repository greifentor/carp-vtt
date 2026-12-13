package de.ollie.carp.vtt.restclient.mapper;

import de.ollie.carp.vtt.core.service.model.event.TokenPositionRemoveEvent;
import de.ollie.carp.vtt.core.service.model.event.TokenPositionUpdateEvent;
import de.ollie.carp.vtt.restclient.model.TokenMapDataDto;
import jakarta.inject.Named;

@Named
public class TokenPositionDtoMapper {

	public TokenMapDataDto map(TokenPositionUpdateEvent tokenPositionUpdateEvent) {
		TokenMapDataDto dto = new TokenMapDataDto();
		dto.setId(tokenPositionUpdateEvent.getEventId());
		dto.setBattleMapPartyScenarioId(tokenPositionUpdateEvent.getBattleMapPartyScenarioId());
		dto.setCounter(tokenPositionUpdateEvent.getCounter());
		dto.setFieldX(tokenPositionUpdateEvent.getFieldX());
		dto.setFieldY(tokenPositionUpdateEvent.getFieldY());
		dto.setSelected(tokenPositionUpdateEvent.isSelected());
		dto.setTokenId(tokenPositionUpdateEvent.getTokenId());
		return dto;
	}

	public TokenMapDataDto map(TokenPositionRemoveEvent tokenPositionRemoveEvent) {
		TokenMapDataDto dto = new TokenMapDataDto();
		dto.setId(tokenPositionRemoveEvent.getId());
		return dto;
	}
}
