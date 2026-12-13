package de.ollie.carp.vtt.restserver.rest.mapper;

import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapDataImpl;
import de.ollie.carp.vtt.restserver.rest.model.TokenMapDataDto;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.ObjectFactory;

/**
 * GENERATED CODE - DO NOT TOUCH
 *
 * Remove this comment to suspend class from generation process.
 */
@Mapper(componentModel = "spring")
public interface TokenMapDataDtoMapper {
	TokenMapData toModel(TokenMapDataDto dto);

	List<TokenMapData> toModels(List<TokenMapDataDto> dto);

	TokenMapDataDto toDto(TokenMapData model);

	List<TokenMapDataDto> toDtos(List<TokenMapData> models);

	@ObjectFactory
	default TokenMapData createTokenMapData() {
		return new TokenMapDataImpl();
	}
}
