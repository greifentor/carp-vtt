package de.ollie.carp.vtt.core.service.impl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.core.service.model.Token;
import de.ollie.carp.vtt.core.service.model.event.TokenPositionUpdateEvent;
import de.ollie.carp.vtt.core.service.port.persistence.TokenUpdatePersistencePort;
import java.math.BigDecimal;
import java.util.UUID;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TokenPositionServiceImplTest {

	private static final UUID ID = UUID.randomUUID();
	private static final UUID BATTLE_MAP_ID = UUID.randomUUID();
	private static final UUID BATTLE_MAP_PARTY_SCENARIO_ID = UUID.randomUUID();
	private static final BigDecimal FIELD_X = new BigDecimal(4711);
	private static final BigDecimal FIELD_Y = new BigDecimal(815);
	private static final UUID TOKEN_ID = UUID.randomUUID();

	@Mock
	private TokenUpdatePersistencePort tokenUpdatePort;

	@InjectMocks
	private TokenPositionServiceImpl unitUnderTest;

	@Nested
	class updateTokenPosition_TokenPositionUpdateEvent {

		@Mock
		private BattleMap battleMap;

		@Mock
		private BattleMapPartyScenario battleMapPartyScenario;

		@Mock
		private Token token;

		@Test
		void throwsAnException_passingANullValueAs_TokenPositionUpdateEvent() {
			assertThrows(IllegalArgumentException.class, () -> unitUnderTest.updateTokenPosition(null));
		}

		@Test
		void callsThePersistencePortMethodCorrectly() {
			// Prepare
			when(battleMapPartyScenario.getId()).thenReturn(BATTLE_MAP_PARTY_SCENARIO_ID);
			// Run
			unitUnderTest.updateTokenPosition(
				new TokenPositionUpdateEvent(ID, token, battleMapPartyScenario, 1, FIELD_X, FIELD_Y, true)
			);
			// Check
			verify(tokenUpdatePort, times(1)).updateTokenPosition(ID, BATTLE_MAP_PARTY_SCENARIO_ID, FIELD_X, FIELD_Y, 1);
		}
	}
}
