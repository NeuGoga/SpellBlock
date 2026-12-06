package com.neugoga.spellblock.table;

import com.neugoga.spellblock.library.CardKey;
import com.neugoga.spellblock.library.Finish;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class TableCardCountersTest {
	@Test
	void powerAndToughnessIndependent() {
		TableCard card = TableCard.pureToken("0/0", 0, 0).withId(1);
		card = card.addPower(3).addToughness(-1);
		assertEquals(3, card.power());
		assertEquals(-1, card.toughness());
	}

	@Test
	void bothStepsTogether() {
		TableCard card = TableCard.pureToken("0/0", 0, 0).addBoth(2).addBoth(-1);
		assertEquals(1, card.power());
		assertEquals(1, card.toughness());
	}

	@Test
	void tokenCopyClearsCountersAndPreservesPureTokenLabel() {
		TableCard source = TableCard.pureToken("2/2", 2, 2).withId(2).withTapped(true).addPower(5).addLoyalty(3);
		TableCard copy = source.asTokenCopy();
		assertTrue(copy.token());
		assertFalse(copy.tapped());
		assertEquals("2/2", copy.label());
		assertEquals(0, copy.power());
		assertEquals(0, copy.loyalty());
	}

	@Test
	void normalCardTokenCopyKeepsArtAndClearsLabelAndState() {
		TableCard source = TableCard.of(new CardKey("oracle-1", "print-1", Finish.FOIL), false)
			.withId(7)
			.withTapped(true)
			.withFlipped(true)
			.withOwner("NORTH")
			.addMarkers(4);
		TableCard copy = source.asTokenCopy().withId(12).withOwner("");
		assertTrue(copy.token());
		assertFalse(copy.faceDown());
		assertFalse(copy.tapped());
		assertTrue(copy.flipped());
		assertEquals("", copy.ownerSeat());
		assertEquals("", copy.label());
		assertEquals(12, copy.id());
		assertEquals("oracle-1", copy.oracleId());
		assertEquals("print-1", copy.printingId());
		assertEquals("FOIL", copy.finish());
		assertEquals(0, copy.markers());
	}
}
