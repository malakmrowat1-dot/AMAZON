package test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class PlayListIterator implements Iterator<String> {

    private final Deque<Item> stack = new ArrayDeque<>();

    public PlayListIterator(PlayList pl) {
        stack.push(pl);
    }

    @Override
    public boolean hasNext() {
        while (!stack.isEmpty()) {

            if (stack.peek() instanceof Song) {
                return true;
            }

            PlayList list = (PlayList) stack.pop();
            Deque<Item> reversed = new ArrayDeque<>();

            for (Item child : list.getItems()) {
                reversed.push(child);
            }

            for (Item child : reversed) {
                stack.push(child);
            }
        }

        return false;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }

        return stack.pop().name;
    }
}
