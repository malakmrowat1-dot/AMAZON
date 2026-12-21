package test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * DFS iterator over the song names of a PlayList (Composite).
 *
 * Kept from human/: the stack holds the Items that are still waiting to be
 * visited, and the top of the stack is the look-ahead. hasNext() only opens
 * play lists until a leaf is on top; it never removes a leaf, so calling it
 * again changes nothing. next() is the only method that consumes a leaf.
 * No extra "nextSong / ready" fields are needed (unlike ai/).
 *
 * Changed after comparing with ai/:
 *  1. The composite test is "instanceof PlayList"; every other Item is a leaf.
 *     human/ asked "is it a Song?" and cast everything else to PlayList, which
 *     threw ClassCastException for a plain Item.
 *  2. null slots (and a null items array) are skipped, not dereferenced.
 *  3. Children are pushed by walking the array backwards, instead of building
 *     a temporary reversed Deque for every play list.
 *
 * Trade-off kept on purpose: opening a play list pushes all of its children at
 * once, so the stack can hold the remaining siblings of every level (ai/ keeps
 * only one iterator per level, O(depth)). For play lists this is small, and
 * the simpler state was worth it.
 */
public class PlayListIterator implements Iterator<String> {

	private final Deque<Item> stack = new ArrayDeque<>();

	public PlayListIterator(PlayList pl) {
		if (pl != null)
			stack.push(pl);
	}

	@Override
	public boolean hasNext() {
		while (!stack.isEmpty() && stack.peek() instanceof PlayList) {
			Item[] children = ((PlayList) stack.pop()).getItems();
			if (children == null)
				continue;
			for (int i = children.length - 1; i >= 0; i--)  // first child ends on top
				if (children[i] != null)
					stack.push(children[i]);
		}
		return !stack.isEmpty();  // top is a leaf
	}

	@Override
	public String next() {
		if (!hasNext())
			throw new NoSuchElementException();
		return stack.pop().name;
	}
}
