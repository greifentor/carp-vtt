package de.ollie.carp.vtt.core.service.model.event;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import de.ollie.carp.vtt.core.service.model.BattleMap;
import de.ollie.carp.vtt.core.service.model.BattleMapPartyScenario;
import de.ollie.carp.vtt.core.service.model.Party;
import de.ollie.carp.vtt.core.service.model.Scenario;
import de.ollie.carp.vtt.core.service.model.Token;
import java.math.BigDecimal;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TokenPositionUpdateEventTest {

	private static final int COUNTER = 4711;
	private static final BigDecimal FIELD_X = new BigDecimal(4711);
	private static final BigDecimal FIELD_Y = new BigDecimal(815);
	private static final UUID ID = UUID.randomUUID();

	@Mock
	private BattleMap battleMap;

	@Mock
	private BattleMapPartyScenario battleMapPartyScenario;

	@Mock
	private Party party;

	@Mock
	private Scenario scenario;

	@Mock
	private Token token;

	private TokenPositionUpdateEvent unitUnderTest;

	@BeforeEach
	private void beforeEach() {
		unitUnderTest = new TokenPositionUpdateEvent(ID, token, battleMapPartyScenario, COUNTER, FIELD_X, FIELD_Y, true);
	}

	@Nested
	class constructor_AllArguments {

		@Test
		void throwsAnException_passingANullValueAs_FieldX() {
			assertThrows(
				IllegalArgumentException.class,
				() -> new TokenPositionUpdateEvent(ID, token, battleMapPartyScenario, COUNTER, null, FIELD_Y, true)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_FieldY() {
			assertThrows(
				IllegalArgumentException.class,
				() -> new TokenPositionUpdateEvent(ID, token, battleMapPartyScenario, COUNTER, FIELD_X, null, true)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_Id() {
			assertThrows(
				IllegalArgumentException.class,
				() -> new TokenPositionUpdateEvent(null, token, battleMapPartyScenario, COUNTER, FIELD_X, FIELD_Y, true)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_Map() {
			assertThrows(
				IllegalArgumentException.class,
				() -> new TokenPositionUpdateEvent(ID, token, null, COUNTER, FIELD_X, FIELD_Y, true)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_Token() {
			assertThrows(
				IllegalArgumentException.class,
				() -> new TokenPositionUpdateEvent(ID, null, battleMapPartyScenario, COUNTER, FIELD_X, FIELD_Y, true)
			);
		}
	}

	@Nested
	class IdGetters {

		@Test
		void getId_returnsTheIdOfTheRecord() {
			assertEquals(ID, unitUnderTest.getEventId());
		}

		@Test
		void getMapId_returnsTheIdOfTheMap() {
			// Prepare
			when(battleMap.getId()).thenReturn(ID);
			when(battleMapPartyScenario.getBattleMap()).thenReturn(battleMap);
			// Run & Check
			assertEquals(ID, unitUnderTest.getBattleMapId());
		}

		@Test
		void getPartyId_returnsTheIdOfTheParty() {
			// Prepare
			when(party.getId()).thenReturn(ID);
			when(battleMapPartyScenario.getParty()).thenReturn(party);
			// Run & Check
			assertEquals(ID, unitUnderTest.getPartyId());
		}

		@Test
		void getScenarioId_returnsTheIdOfTheScenario() {
			// Prepare
			when(scenario.getId()).thenReturn(ID);
			when(battleMapPartyScenario.getScenario()).thenReturn(scenario);
			// Run & Check
			assertEquals(ID, unitUnderTest.getScenarioId());
		}

		@Test
		void getTokenId_returnsTheIdOfTheToken() {
			// Prepare
			when(token.getId()).thenReturn(ID);
			// Run & Check
			assertEquals(ID, unitUnderTest.getTokenId());
		}
	}
}
