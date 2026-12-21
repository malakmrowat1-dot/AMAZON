package test;

import java.util.Iterator;
import java.util.NoSuchElementException;

/** Edge cases beyond MainTrain. Run: java test.ExtraTests */
public class ExtraTests {
	static int fails = 0;
	static void check(boolean ok, String msg) { if (!ok) { fails++; System.out.println("FAIL: " + msg); } }
	static String all(PlayList pl) { StringBuilder sb = new StringBuilder(); for (String s : pl) sb.append(s).append(','); return sb.toString(); }

	public static void main(String[] args) {
		// 1. empty play list
		check(all(new PlayList("E", new Item[]{})).isEmpty(), "empty play list");
		// 2. play lists that contain only empty play lists
		PlayList e1 = new PlayList("E1", new Item[]{});
		PlayList e2 = new PlayList("E2", new Item[]{e1, new PlayList("E3", new Item[]{})});
		check(all(e2).isEmpty(), "nested empty play lists");
		// 3. empty sub-list between songs, and at the end
		PlayList mix = new PlayList("M", new Item[]{new Song("a"), e1, new Song("b"), e2});
		check(all(mix).equals("a,b,"), "empty sub-lists between songs: " + all(mix));
		// 4. the example from the assignment text (PL0)
		PlayList pl3 = new PlayList("PL3", new Item[]{new Song("Song31")});
		PlayList pl2 = new PlayList("PL2", new Item[]{new Song("Song21"), pl3});
		PlayList pl1 = new PlayList("PL1", new Item[]{new Song("Song11"), new Song("Song12"), pl2});
		PlayList pl0 = new PlayList("PL0", new Item[]{new Song("Song01"), pl1, new Song("Song02")});
		check(all(pl0).equals("Song01,Song11,Song12,Song21,Song31,Song02,"), "assignment example: " + all(pl0));
		// 5. hasNext() is idempotent
		Iterator<String> it = mix.iterator();
		check(it.hasNext() && it.hasNext() && it.hasNext(), "hasNext repeated");
		check("a".equals(it.next()), "first after repeated hasNext");
		// 6. next() without hasNext()
		it = mix.iterator();
		check("a".equals(it.next()) && "b".equals(it.next()), "next without hasNext");
		// 7. next() after the end -> NoSuchElementException
		try { it.next(); check(false, "expected NoSuchElementException"); } catch (NoSuchElementException ok) {}
		check(!it.hasNext(), "hasNext false after end");
		// 8. two independent iterators over the same play list
		Iterator<String> a = pl0.iterator(), b = pl0.iterator();
		a.next(); a.next();
		check("Song01".equals(b.next()) && "Song12".equals(a.next()), "independent iterators");
		// 9. the same sub play list shared twice (a DAG, not a cycle)
		PlayList shared = new PlayList("S", new Item[]{new Song("x")});
		check(all(new PlayList("D", new Item[]{shared, shared})).equals("x,x,"), "shared sub-list");
		// 10. very deep nesting (10,000 levels) - no StackOverflowError
		PlayList deep = new PlayList("L0", new Item[]{new Song("bottom")});
		for (int i = 1; i < 10000; i++) deep = new PlayList("L" + i, new Item[]{deep});
		try { check(all(deep).equals("bottom,"), "deep nesting"); }
		catch (StackOverflowError e) { check(false, "deep nesting: StackOverflowError"); }

		// 11. an Item that is neither Song nor PlayList (Item is a concrete class, so this is legal input)
		try { check(all(new PlayList("G", new Item[]{new Song("a"), new Item("podcast")})).equals("a,podcast,"), "plain Item treated as a leaf"); }
		catch (RuntimeException e) { check(false, "plain Item treated as a leaf: " + e); }
		// 12. a null slot inside the items array
		try { check(all(new PlayList("N", new Item[]{new Song("a"), null, new Song("b")})).equals("a,b,"), "null item skipped"); }
		catch (RuntimeException e) { check(false, "null item skipped: " + e); }

		System.out.println(fails == 0 ? "all extra tests passed" : fails + " extra tests failed");
	}
}
