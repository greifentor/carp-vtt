package de.ollie.carp.vtt.core.service.model;

import de.ollie.carp.vtt.core.shared.model.TokenInfoProvider;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Data;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Data
public class TokenMapPartyScenario {

	private UUID id;
	private BattleMapPartyScenario battleMapPartyScenario;
	private int counter;
	private TokenInfoProvider token;
	private BigDecimal fieldX;
	private BigDecimal fieldY;
}
