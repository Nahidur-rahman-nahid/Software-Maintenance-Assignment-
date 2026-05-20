# Task 2 — YELLOW

## Task name and complaint/request

Users complained that they can’t select yellow.

## Prompt(s) used

“Task YELLOW: Users cannot select yellow. Inspect the RGB slider logic. Explain the bug and propose a fix plan without code. Include a quick test.”

## LLM model name and version

GPT-5.2-Codex

## Explanation of why the issue appeared (by LLM)

The color change listener constructed a `Color` using the green slider value for both green and blue channels, so the blue slider was ignored. This prevented setting blue to 0 while keeping red and green high, making yellow unreachable.

## Explanation of how the LLM solved the issue (by LLM)

The listener was updated to use the blue slider value for the blue channel so RGB is formed correctly.

## Where the fix was applied in the code (by LLM)

`c:\Users\Redmi\Desktop\8th semester\Software Project Management\paint\Paint\edu\cmu\hcii\paint\PaintWindow.java` in the `colorChangeListener`.

## Number of lines changed (by LLM)

5 lines.

---

# Task 3 — UNDO

## Task name and complaint/request

Users complained that the “Undo my last stroke” button doesn’t always work.

## Prompt(s) used

“Task UNDO: ‘Undo my last stroke’ doesn’t always work. Inspect undo history logic. Explain the failure mode and propose a fix plan without code. Include verification steps.”

## LLM model name and version

GPT-5.2-Codex

## Explanation of why the issue appeared (by LLM)

`undo()` assumes history is non-empty and doesn’t repaint after restoring. If history is empty it throws; if it restores without repaint, the UI may not update.

## Explanation of how the LLM solved the issue (by LLM)

Added a guard for empty history and repainted after restoring history.

## Where the fix was applied in the code (by LLM)

`c:\Users\Redmi\Desktop\8th semester\Software Project Management\paint\Paint\edu\cmu\hcii\paint\PaintCanvas.java` in `undo()`.

## Number of lines changed (by LLM)

5 lines.

---

# Task 5 — THICKNESS

## Task name and complaint/request

Users requested control over the stroke thickness of the pencil, eraser, and line tools.

## Prompt(s) used

“Task THICKNESS: Users want control over stroke thickness for pencil/eraser/line. Propose UI changes and wiring to propagate thickness to drawing logic include verification steps which file do we need to change.”

## LLM model name and version

GPT-5.2-Codex

## Explanation of why the issue appeared (by LLM)

There was no thickness UI wired to `objectConstructor.setThickness`, so thickness stayed fixed.

## Explanation of how the LLM solved the issue (by LLM)

Added a thickness slider to the control panel and wired it to update the constructor’s thickness.

## Where the fix was applied in the code (by LLM)

`c:\Users\Redmi\Desktop\8th semester\Software Project Management\paint\Paint\edu\cmu\hcii\paint\PaintWindow.java`.

## Number of lines changed (by LLM)

18 lines.
