package test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Depth-first iterator over the song names of a PlayList (Composite).
 *
 * Design (AI version):
 *  - The DFS state is an explicit stack of iterators, one per play list that
 *    is currently "open" on the path from the root to the current position.
 *    The top of the stack is the deepest play list we are walking through.
 *  - The traversal is lazy: a sub-play-list is only opened when the DFS
 *    reaches it, so memory is O(depth), not O(number of songs).
 *  - hasNext() does the actual work of advancing to the next Song and caches
 *    it in {@code nextSong}. It is idempotent: calling it many times in a row
 *    does not skip songs.
 *  - next() only consumes the cached song (a flag, not null, marks it, so a song named null is still returned), and follows the Iterator contract
 *    by throwing NoSuchElementException when there are no more songs.
 */
public class PlayListIterator implements Iterator<String> {

	private final Deque<Iterator<Item>> stack = new ArrayDeque<>();
	private String nextSong;  // look-ahead value
	private boolean ready;    // true when nextSong holds a song not yet returned

	public PlayListIterator(PlayList pl) {
		if (pl != null && pl.getItems() != null)
			stack.push(Arrays.asList(pl.getItems()).iterator());
	}

	@Override
	public boolean hasNext() {
		while (!ready && !stack.isEmpty()) {
			Iterator<Item> top = stack.peek();
			if (!top.hasNext()) {          // finished this play list -> go back up
				stack.pop();
				continue;
			}
			Item item = top.next();
			if (item instanceof PlayList) { // composite -> go one level deeper
				Item[] children = ((PlayList) item).getItems();
				if (children != null)
					stack.push(Arrays.asList(children).iterator());
			} else if (item != null) {      // leaf (Song) -> found the next name
				nextSong = item.name;
				ready = true;
			}
		}
		return ready;
	}

	@Override
	public String next() {
		if (!hasNext())
			throw new NoSuchElementException();
		String s = nextSong;
		nextSong = null;
		ready = false;
		return s;
	}
}
