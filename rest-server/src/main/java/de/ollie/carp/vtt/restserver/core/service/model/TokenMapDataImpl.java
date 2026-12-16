package de.ollie.carp.vtt.restserver.core.service.model;

import de.ollie.carp.vtt.core.shared.model.TokenSize;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Data;

@Data
public class TokenMapDataImpl implements TokenMapData {

	private BattleMapPartyScenario battleMapPartyScenario;
	private Token token;
	private int counter;
	private BigDecimal fieldX;
	private BigDecimal fieldY;
	private boolean selected;
	private UUID id;

	@Override
	public byte[] getImage() {
		return token.getImage();
	}

	@Override
	public String getName() {
		return token.getName();
	}

	@Override
	public TokenSize getTokenSize() {
		return token.getTokenSize();
	}
}
