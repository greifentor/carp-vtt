package de.ollie.carp.vtt.restserver.rest;

import de.ollie.carp.vtt.graphics.manager.DefaultTokenPaintManager;
import de.ollie.carp.vtt.graphics.manager.GraphicsManager;
import de.ollie.carp.vtt.graphics.manager.model.TokenMap;
import de.ollie.carp.vtt.graphics.manager.model.TokenMap.MapToken;
import de.ollie.carp.vtt.graphics.manager.model.TokenMap.MapTokenId;
import de.ollie.carp.vtt.graphics.manager.model.TokenPaintManager;
import de.ollie.carp.vtt.restserver.core.service.BattleMapPartyScenarioService;
import de.ollie.carp.vtt.restserver.core.service.BattleMapService;
import de.ollie.carp.vtt.restserver.core.service.PartyService;
import de.ollie.carp.vtt.restserver.core.service.TokenMapDataService;
import de.ollie.carp.vtt.restserver.core.service.TokenService;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMap;
import de.ollie.carp.vtt.restserver.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.restserver.core.service.model.TokenMapData;
import de.ollie.carp.vtt.restserver.rest.api.ImageApi;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.NoSuchElementException;
import java.util.UUID;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ImageRestController implements ImageApi {

	private final BattleMapService battleMapService;
	private final BattleMapPartyScenarioService battleMapPartyScenarioService;
	private final GraphicsManager graphicsManager;
	private final PartyService partyService;
	private final TokenService tokenService;

	private final TokenMapDataService tokenMapDataService;

	@Override
	public ResponseEntity<Resource> getBattleMapRendered(UUID battleMapPartyScenarioId) {
		BattleMapPartyScenario battleMapPartyScenario = battleMapPartyScenarioService
			.findById(battleMapPartyScenarioId)
			.orElseThrow(() ->
				new NoSuchElementException("No battleMapPartyScenario not found with id: " + battleMapPartyScenarioId)
			);
		TokenMap tokenMap = createTokenMap(battleMapPartyScenario);
		BattleMap battleMap = battleMapPartyScenario.getBattleMap();
		TokenMapData selected = tokenMapDataService.getSelectedToken(battleMapPartyScenario);
		MapToken selectedToken = selected != null
			? new MapToken(
				selected,
				tokenMap.getNextCounterFor(selected),
				new MapTokenId(selected.getId()),
				selected.isSelected(),
				null
			)
			: null;
		try {
			BufferedImage imageIconBattleMap = ImageIO.read(new ByteArrayInputStream(battleMap.getImageContent()));
			graphicsManager.paintBattleMapForScenarioAndParty(
				(Graphics2D) imageIconBattleMap.getGraphics(),
				tokenMap,
				selectedToken,
				new ImageIcon(imageIconBattleMap),
				null,
				this::isSelectedTokenSelected
			);
			// Bild serialisieren
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(imageIconBattleMap, "png", baos);
			byte[] imageBytes = baos.toByteArray();
			// Resource erzeugen
			ByteArrayResource resource = new ByteArrayResource(imageBytes);
			return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).contentLength(imageBytes.length).body(resource);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
		}
	}

	private boolean isSelectedTokenSelected(MapToken mapToken, MapToken selectedToken) {
		return mapToken.isSelected();
	}

	private TokenMap createTokenMap(BattleMapPartyScenario battleMapPartyScenario) {
		TokenMap tokenMap = new TokenMap();
		tokenMapDataService
			.findAllByBattleMapPartyScenario(battleMapPartyScenario)
			.forEach(td -> {
				TokenPaintManager tokenPaintManager = new DefaultTokenPaintManager();
				MapTokenId id = new MapTokenId(td.getId());
				// System.out.println("Token-Id: " + td.getId());
				// de.ollie.carp.vtt.restserver.core.service.model.Token token =
				// tokenService.findById(td.getId()).get();
				// TokenPaintManager tokenPaintManager = null;
				// Party party = partyService
				// .findById(partyId)
				// .orElseThrow(() -> new NoSuchElementException("No party found with id: " +
				// partyId));
				// DndTokenBattleMapPartyScenarioData dtbmps = new
				// DndTokenBattleMapPartyScenarioDataImpl();
				// dtbmps.setCurrentHitPoints(75);
				// if (party.getRuleSystem() == RuleSystem.DND) {
				// tokenPaintManager = new DndTokenPaintManager(dtbmps, 75, td.getTokenSize());
				// }
				tokenMap.put(
					id,
					new MapToken(td, td.getCounter(), id, td.isSelected(), td.getFieldX(), td.getFieldY(), tokenPaintManager)
				);
			});
		return tokenMap;
	}
}
