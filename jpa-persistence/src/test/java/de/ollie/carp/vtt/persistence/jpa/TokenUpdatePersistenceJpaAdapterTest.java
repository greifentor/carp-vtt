package de.ollie.carp.vtt.persistence.jpa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.ollie.carp.vtt.core.service.UuidService;
import de.ollie.carp.vtt.core.service.model.TokenMapData;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.BattleMapPartyScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.PartyDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.ScenarioDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenDbo;
import de.ollie.carp.vtt.persistence.jpa.dbo.TokenMapDataDbo;
import de.ollie.carp.vtt.persistence.jpa.mapper.TokenDboMapper;
import de.ollie.carp.vtt.persistence.jpa.mapper.TokenMapDataDboMapper;
import de.ollie.carp.vtt.persistence.jpa.repository.BattleMapDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.BattleMapPartyScenarioDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.PartyDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.ScenarioDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.TokenDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.TokenMapDataDboRepository;
import de.ollie.carp.vtt.persistence.jpa.repository.TokenMapPartyScenarioDboRepository;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TokenUpdatePersistenceJpaAdapterTest {

	private static final int COUNTER = 1;
	private static final BigDecimal FIELD_X = new BigDecimal(1701);
	private static final BigDecimal FIELD_Y = new BigDecimal(4711);
	private static final UUID ID = UUID.randomUUID();
	private static final UUID BATTLE_MAP_ID = UUID.randomUUID();
	private static final UUID BATTLE_MAP_PARTY_SCENARIO_ID = UUID.randomUUID();
	private static final UUID PARTY_ID = UUID.randomUUID();
	private static final UUID SCENARIO_ID = UUID.randomUUID();
	private static final UUID TOKEN_ID = UUID.randomUUID();

	@Mock
	private BattleMapDbo battleMapDbo;

	@Mock
	private BattleMapPartyScenarioDbo battleMapPartyScenarioDbo;

	@Mock
	private BattleMapPartyScenarioDboRepository battleMapPartyScenarioDboRepository;

	@Mock
	private PartyDbo partyDbo;

	@Mock
	private ScenarioDbo scenarioDbo;

	@Mock
	private TokenDbo tokenDbo;

	@Mock
	private TokenMapDataDbo tokenMapDataDbo;

	@Mock
	private BattleMapDboRepository battleMapDboRepository;

	@Mock
	private PartyDboRepository partyDboRepository;

	@Mock
	private ScenarioDboRepository scenarioDboRepository;

	@Mock
	private TokenMapPartyScenarioDboRepository tokenMapPartyScenarioDboRepository;

	@Mock
	private TokenMapDataDboMapper tokenMapDataDboMapper;

	@Mock
	private TokenMapDataDboRepository tokenMapDataDboRepository;

	@Mock
	private TokenDboMapper tokenDboMapper;

	@Mock
	private TokenDboRepository tokenDboRepository;

	@Mock
	private UuidService uuidService;

	@InjectMocks
	private TokenUpdatePersistenceJpaAdapter unitUnderTest;

	@Nested
	class findAllBy_UUID_UUID_UUID {

		@Test
		void throwsAnException_passingANullValueAs_MapId() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.findAllByMapPartyScenario(null, PARTY_ID, SCENARIO_ID)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_PartyId() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.findAllByMapPartyScenario(BATTLE_MAP_ID, null, SCENARIO_ID)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_ScenarioId() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.findAllByMapPartyScenario(BATTLE_MAP_ID, PARTY_ID, null)
			);
		}

		@Test
		void returnsACorrectListOfModels() {
			// Prepare
			TokenMapData expected = mock(TokenMapData.class);
			when(battleMapDboRepository.findById(BATTLE_MAP_ID)).thenReturn(Optional.of(battleMapDbo));
			when(partyDboRepository.findById(PARTY_ID)).thenReturn(Optional.of(partyDbo));
			when(scenarioDboRepository.findById(SCENARIO_ID)).thenReturn(Optional.of(scenarioDbo));
			when(tokenMapDataDboMapper.toModel(tokenMapDataDbo)).thenReturn(expected);
			when(battleMapPartyScenarioDboRepository.findByBattleMapAndPartyAndScenario(battleMapDbo, partyDbo, scenarioDbo))
				.thenReturn(Optional.of(tokenMapDataDbo));
			// Run
			Optional<TokenMapData> returned = unitUnderTest.findAllByMapPartyScenario(BATTLE_MAP_ID, PARTY_ID, SCENARIO_ID);
			// Check
			assertEquals(Optional.of(expected), returned);
		}
	}

	@Nested
	class updateTokenPosition_UUID_UUID_UUID_UUID_Coordinates {

		@Test
		void throwsAnException_passingANullValueAs_FieldX() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.updateTokenPosition(ID, BATTLE_MAP_PARTY_SCENARIO_ID, TOKEN_ID, null, FIELD_Y, COUNTER)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_FieldY() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.updateTokenPosition(ID, BATTLE_MAP_PARTY_SCENARIO_ID, TOKEN_ID, FIELD_X, null, COUNTER)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_Id() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.updateTokenPosition(null, BATTLE_MAP_PARTY_SCENARIO_ID, TOKEN_ID, FIELD_X, FIELD_Y, COUNTER)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_MapId() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.updateTokenPosition(ID, null, TOKEN_ID, FIELD_X, FIELD_Y, COUNTER)
			);
		}

		@Test
		void throwsAnException_passingANullValueAs_TokenId() {
			assertThrows(
				IllegalArgumentException.class,
				() -> unitUnderTest.updateTokenPosition(ID, BATTLE_MAP_PARTY_SCENARIO_ID, null, FIELD_X, FIELD_Y, COUNTER)
			);
		}

		@Test
		void callsTheRepositoryMethodCorrectly_forAnUpdate() {
			// Prepare
			TokenMapDataDbo dbo = new TokenMapDataDbo()
				.setBattleMapPartyScenario(battleMapPartyScenarioDbo)
				.setFieldX(FIELD_X.add(new BigDecimal(1)))
				.setFieldY(FIELD_Y.add(new BigDecimal(1)))
				.setId(ID);
			when(battleMapPartyScenarioDboRepository.findById(BATTLE_MAP_PARTY_SCENARIO_ID))
				.thenReturn(Optional.of(battleMapPartyScenarioDbo));
			when(tokenDboRepository.findById(TOKEN_ID)).thenReturn(Optional.of(tokenDbo));
			when(tokenMapDataDboRepository.findById(ID)).thenReturn(Optional.of(dbo));
			// Run
			unitUnderTest.updateTokenPosition(ID, BATTLE_MAP_PARTY_SCENARIO_ID, TOKEN_ID, FIELD_X, FIELD_Y, COUNTER);
			// Check
			assertEquals(FIELD_X, dbo.getFieldX());
			assertEquals(FIELD_Y, dbo.getFieldY());
			verify(tokenMapDataDboRepository, times(1)).save(dbo);
		}

		@Test
		void callsTheRepositoryMethodCorrectly_forACreate() {
			// Prepare
			TokenMapDataDbo dbo = new TokenMapDataDbo()
				.setBattleMapPartyScenario(battleMapPartyScenarioDbo)
				.setFieldX(FIELD_X.add(new BigDecimal(1)))
				.setFieldY(FIELD_Y.add(new BigDecimal(1)))
				.setId(ID);
			when(battleMapPartyScenarioDboRepository.findById(BATTLE_MAP_PARTY_SCENARIO_ID))
				.thenReturn(Optional.of(battleMapPartyScenarioDbo));
			when(tokenDboRepository.findById(TOKEN_ID)).thenReturn(Optional.of(tokenDbo));
			when(tokenMapDataDboRepository.findById(ID)).thenReturn(Optional.of(dbo));
			// Run
			unitUnderTest.updateTokenPosition(ID, BATTLE_MAP_PARTY_SCENARIO_ID, TOKEN_ID, FIELD_X, FIELD_Y, COUNTER);
			// Check
			verify(tokenMapDataDboRepository, times(1)).save(dbo);
		}
	}
}
