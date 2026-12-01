# Phase 2 Plan – GUI

## Goal
Replace the console interface with a Swing GUI that supports click-to-move play, move history, and basic settings.

## Features delivered
- 8×8 board displayed with Unicode pieces
- Click-to-select and click-to-move
- Move history panel
- Undo last move
- Settings window (board colors, piece colors)
- King-capture win condition (temporary; replaced in Phase 3)

## Notes
- Board orientation: white at the bottom (row 0–1).
- Coordinate mapping between GUI rows and Position objects uses a 7-row flip.