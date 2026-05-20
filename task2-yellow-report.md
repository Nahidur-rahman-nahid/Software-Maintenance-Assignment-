# Task 1 — SCROLL

## Task name and complaint/request

Users complained that scroll bars don’t always appear after painting outside the canvas, but when they do appear, the canvas doesn’t look right.

## Prompt(s) used

“Task SCROLL: Users say scroll bars don’t always appear after painting outside the canvas; when they do, the canvas doesn’t look right. Inspect PaintCanvas and PaintWindow. Explain the root cause and propose a fix plan without code. Include how to test it.”

## LLM model name and version

GPT-5.2-Codex

## Explanation of why the issue appeared (by LLM)

The canvas preferred size never grew with drawn content, so the scroll pane didn’t show scrollbars. Also, the background fill used the X coordinate for both axes, causing visual misalignment when scrolled.

## Explanation of how the LLM solved the issue (by LLM)

Updated preferred size based on drawn object bounds and fixed the background fill to use the proper Y coordinate.

## Where the fix was applied in the code (by LLM)

`c:\Users\Redmi\Desktop\8th semester\Software Project Management\paint\Paint\edu\cmu\hcii\paint\PaintCanvas.java`.

## Number of lines changed (by LLM)

41 lines.

## Verification steps

Launch app → draw beyond initial canvas bounds → confirm scrollbars appear and background renders correctly when scrolling.

---

# Task 2 — YELLOW

## Explanation of why the issue appeared (by LLM)

The color change listener constructed a `Color` using the green slider value for both green and blue channels, so the blue slider was ignored. This prevented setting blue to 0 while keeping red and green high, making yellow unreachable.

## Explanation of how the LLM solved the issue (by LLM)

The listener was updated to use the blue slider value for the blue channel so RGB is formed correctly.

## Where the fix was applied in the code (by LLM)

`c:\Users\Redmi\Desktop\8th semester\Software Project Management\paint\Paint\edu\cmu\hcii\paint\PaintWindow.java` in the `colorChangeListener`.

## Number of lines changed (by LLM)

1 line.

## Verification steps

Launch app → set Red=255, Green=255, Blue=0 → confirm current color preview and strokes are yellow.

---

# Task 3 — UNDO

## Task name and complaint/request

Users requested the ability to undo strokes.

## Prompt(s) used

“Task UNDO: Users want to undo strokes. Propose a solution and include test steps.”

## LLM model name and version

GPT-5.2-Codex

## Explanation of why the issue appeared (by LLM)

There was no undo mechanism, so users couldn’t undo strokes.

## Explanation of how the LLM solved the issue (by LLM)

Added an undo mechanism using a `Stack` to store and restore strokes.

## Where the fix was applied in the code (by LLM)

`c:\Users\Redmi\Desktop\8th semester\Software Project Management\paint\Paint\edu\cmu\hcii\paint\PaintWindow.java`.

## Number of lines changed (by LLM)

5 lines.

## Verification steps

Draw multiple strokes → undo repeatedly to empty → confirm no errors and canvas updates each time; press undo with no history and confirm no change.

# Task 4 — LINE

## Task name and complaint/request

Users requested a line tool; there’s a radio button for it, but it doesn’t work.

## Prompt(s) used

“Task LINE: There is a line tool radio button but it doesn’t work. Identify missing class or logic. Explain what needs to be added or wired; include test steps then code to fix this.”

## LLM model name and version

GPT-5.2-Codex

## Explanation of why the issue appeared (by LLM)

There was no line tool class and no action wired to select it, so the radio button did nothing.

## Explanation of how the LLM solved the issue (by LLM)

Added a `LinePaint` class and wired a `lineAction` to set it as the active tool.

## Where the fix was applied in the code (by LLM)

`LinePaint.java`, `Actions.java`, and `PaintWindow.java`.

## Number of lines changed (by LLM)

40 lines.

## Verification steps

Launch app → select Line tool → click-drag-release → confirm a straight line is drawn and undo removes it.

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

## Verification steps

Launch app → change thickness slider → draw with pencil/eraser/line → confirm stroke width matches slider value; change slider again and verify subsequent strokes update accordingly.
