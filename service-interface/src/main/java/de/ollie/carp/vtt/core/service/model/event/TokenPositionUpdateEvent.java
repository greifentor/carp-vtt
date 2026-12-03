package de.ollie.carp.vtt.core.service.model.event;

import static de.ollie.baselib.util.Check.ensure;

import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.core.service.model.TokenInfoProvider;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@EqualsAndHashCode
@Getter
@ToString
public class TokenPositionUpdateEvent {

	@Setter
	private UUID eventId;

	private BattleMapPartyScenario battleMapPartyScenario;
	private int counter;
	private BigDecimal fieldX;
	private BigDecimal fieldY;
	private boolean selected;
	private TokenInfoProvider token;

	public TokenPositionUpdateEvent(
		UUID eventId,
		TokenInfoProvider token,
		BattleMapPartyScenario battleMapPartyScenario,
		int counter,
		BigDecimal fieldX,
		BigDecimal fieldY,
		boolean selected
	) {
		ensure(battleMapPartyScenario != null, "battle map party scenario cannot be null!");
		ensure(eventId != null, "event id cannot be null!");
		ensure(fieldX != null, "fieldX cannot be null!");
		ensure(fieldY != null, "fieldY cannot be null!");
		ensure(token != null, "token cannot be null!");
		this.eventId = eventId;
		this.battleMapPartyScenario = battleMapPartyScenario;
		this.counter = counter;
		this.fieldX = fieldX;
		this.fieldY = fieldY;
		this.selected = selected;
		this.token = token;
	}

	public UUID getBattleMapId() {
		return battleMapPartyScenario != null ? battleMapPartyScenario.getBattleMap().getId() : null;
	}

	public UUID getBattleMapPartyScenarioId() {
		return (battleMapPartyScenario != null) && (battleMapPartyScenario.getId() != null)
			? battleMapPartyScenario.getId()
			: null;
	}

	public UUID getPartyId() {
		return (battleMapPartyScenario != null) && (battleMapPartyScenario.getParty() != null)
			? battleMapPartyScenario.getParty().getId()
			: null;
	}

	public UUID getScenarioId() {
		return (battleMapPartyScenario != null) && (battleMapPartyScenario.getScenario() != null)
			? battleMapPartyScenario.getScenario().getId()
			: null;
	}

	public UUID getTokenId() {
		return token != null ? token.getId() : null;
	}
}
