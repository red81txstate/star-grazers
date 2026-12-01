# Phase 3 Plan – Rules Enforcement

## Goal
Enforce the basic rules of chess in the GUI: legal-move validation, check, and checkmate.

## Features delivered
- `Board.isCheck(Color)` – detects if a king is under attack
- `Board.isCheckmate(Color)` – detects checkmate
- `Board.isLegalMove(...)` – rejects moves that leave the moving side’s king in check 
- GUI rejects illegal moves with a dialog
- Game ends on checkmate with a winner dialog
- Status label shows whose turn it is and appends “– CHECK!” when appropriate
- Pawn movement direction corrected to match board setup

## Testing
- Scholar’s Mate produces the checkmate dialog
- Own-piece captures are rejected
- Status label updates correctly

## Known limitations
- No castling
- No pawn promotion
- No stalemate detection
- No AI opponent

## UML
See the class diagram included in the submission PDF.