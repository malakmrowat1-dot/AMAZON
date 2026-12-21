# AI Use

## Tool / Model
Claude (Opus 5.5), claude.ai

## Role
Developer: produce an independent solution to `PlayListIterator`, to compare with my own solution in `human/`.

## Main prompt(s)
> Here is the assignment text for exercise 1 (Composite + Iterator) and the starter files
> (`Item`, `Song`, `PlayList`, `PlayListIterator`, `MainTrain`).
> Implement `PlayListIterator` as a `java.util.Iterator<String>` that walks the play list in DFS order
> and returns only song names (not play list names). Do not change the given classes.
> Explain how you keep the DFS state and how `hasNext()` / `next()` follow the Iterator contract.

## Inputs provided
- original assignment text (exercise 1, "תרגילי בית" PDF)
- starter files from `ex1.zip`
- the updated course instructions for exercises 1-8 (for folder structure only)

## Context
Fresh context: yes. The AI did not see my solution in `human/`. It got only the assignment and the starter files.

## Notes
- The AI also wrote `ExtraTests.java`, which covers edge cases that `MainTrain` does not: empty and nested-empty play lists, calling `hasNext()` several times, `next()` after the end, two iterators at once, a sub-list shared twice, and 10,000 levels of nesting.
- After comparing the two versions I added tests 11-12 (a plain `Item` leaf, a `null` slot). They exposed two bugs in `human/` that the AI version did not have.
- I ran `MainTrain` and `ExtraTests` against both `human/` and `ai/` before building `final/`.
