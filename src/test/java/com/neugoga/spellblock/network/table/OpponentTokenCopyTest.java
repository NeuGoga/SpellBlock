package com.neugoga.spellblock.network.table;

import com.neugoga.spellblock.library.CardKey;
import com.neugoga.spellblock.library.Finish;
import com.neugoga.spellblock.network.TableAction;
import com.neugoga.spellblock.table.SeatZones;
import com.neugoga.spellblock.table.TableCard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class OpponentTokenCopyTest {
	@Test
	void parsesCopyOpponentTokenAction() {
		TableAction.Parsed parsed = TableAction.parse("copytok:NORTH");
		assertNotNull(parsed);
		assertEquals(TableAction.COPY_OPPONENT_TOKEN, parsed.action());
		assertEquals("NORTH", parsed.arg());
		assertNull(parsed.action().source());
		assertFalse(parsed.action().isMove());
	}

	@Test
	void buildsTokenCopyForPlayerBoardWithoutOwnerSeat() {
		SeatZones opponent = new SeatZones();
		TableCard opponentCard = TableCard.of(new CardKey("o-sol", "p-sol", Finish.NONFOIL), false)
			.withId(5)
			.withOwner("EAST")
			.withTapped(true)
			.addBoth(2);
		assertTrue(opponent.addBattlefield(opponentCard));

		SeatZones mine = new SeatZones();
		TableCard copy = CardMoves.buildTokenCopy(opponent.battlefield().getFirst(), 99);
		assertTrue(mine.addBattlefield(copy));

		assertEquals(1, opponent.battlefield().size());
		assertEquals(1, mine.battlefield().size());
		TableCard placed = mine.battlefield().getFirst();
		assertEquals(99, placed.id());
		assertTrue(placed.token());
		assertEquals("", placed.ownerSeat());
		assertFalse(placed.tapped());
		assertEquals(0, placed.power());
		assertEquals(0, placed.toughness());
		assertEquals("o-sol", placed.oracleId());
		assertEquals("p-sol", placed.printingId());
	}
}
