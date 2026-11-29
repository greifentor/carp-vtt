package de.ollie.carp.vtt.migration;

import de.ollie.carp.vtt.core.service.BattleMapService;
import de.ollie.carp.vtt.core.service.DndTokenDataService;
import de.ollie.carp.vtt.core.service.TokenService;
import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.core.service.model.BattleMapImpl;
import de.ollie.carp.vtt.core.service.model.DndTokenData;
import de.ollie.carp.vtt.core.service.model.DndTokenDataImpl;
import de.ollie.carp.vtt.core.service.model.Token;
import de.ollie.carp.vtt.core.service.model.TokenImpl;
import de.ollie.carp.vtt.core.service.model.TokenSize;
import de.ollie.carp.vtt.migration.dto.DndDataDTO;
import de.ollie.carp.vtt.migration.dto.ImageDTO;
import de.ollie.carp.vtt.migration.dto.ImageTypeDTO;
import de.ollie.carp.vtt.migration.dto.TokenTypDTO;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;

@Named
@RequiredArgsConstructor
class Migrator {

	private final BattleMapService mapService;
	private final DndTokenDataService dndTokenDataService;
	private final ImageRestClient imageRestClient;
	private final TokenService tokenService;

	@PostConstruct
	void postConstruct() {
		System.out.println("Initializing");
		int page = 0;
		List<ImageDTO> l = imageRestClient.findAllImages(page, 50);
		System.out.println("Read page: " + page);
		while (!l.isEmpty()) {
			l.stream().filter(this::isToMigrate).forEach(this::saveImage);
			System.out.println("Page " + page + " transferred");
			l = imageRestClient.findAllImages(++page, 50);
			System.out.println("Read page: " + page);
		}
	}

	private boolean isToMigrate(ImageDTO image) {
		return isToken(image) || isMap(image);
	}

	private boolean isToken(ImageDTO image) {
		return (
			(image.getTokenTyp() == TokenTypDTO.NPC) ||
			(image.getTokenTyp() == TokenTypDTO.PC) &&
			(image.getImageType() == ImageTypeDTO.ICON)
		);
	}

	private boolean isMap(ImageDTO image) {
		return (image.getImageType() == ImageTypeDTO.MAP);
	}

	private void saveImage(ImageDTO image) {
		if (isToken(image)) {
			tokenService.updateToken(toToken(image));
			if (image.getDndDataDto() != null) {
				dndTokenDataService.save(toDndTokenData(image.getDndDataDto(), UUID.fromString(image.getGlobalId())));
			}
		} else if (isMap(image)) {
			mapService.updateAndPushBattleMap(toBattleMap(image));
		}
	}

	private Token toToken(ImageDTO image) {
		Token token = new TokenImpl();
		token.setId(UUID.fromString(image.getGlobalId()));
		token.setImage(image.getImage());
		token.setName(image.getName());
		token.setTokenSize(mapToTokenSize(image.getWidth()));
		return token;
	}

	private DndTokenData toDndTokenData(DndDataDTO dndDataDto, UUID id) {
		DndTokenData dndTokenData = new DndTokenDataImpl();
		dndTokenData.setMaxHitPoints(dndDataDto.getMaxHitpoints());
		dndTokenData.setId(id);
		return dndTokenData;
	}

	private BattleMap toBattleMap(ImageDTO image) {
		BattleMap battleMap = new BattleMapImpl();
		battleMap.setId(UUID.fromString(image.getGlobalId()));
		battleMap.setImageContent(image.getImage());
		battleMap.setName(image.getName());
		return battleMap;
	}

	private TokenSize mapToTokenSize(int width) {
		if (width == 102) {
			return TokenSize.LARGE;
		} else if (width == 152) {
			return TokenSize.HUGE;
		} else if (width == 202) {
			return TokenSize.GARGANTUAN;
		}
		return TokenSize.MEDIUM;
	}
}
