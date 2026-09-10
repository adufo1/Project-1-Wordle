# Project-1-Wordle
# Android Project 1 - WordMe

Submitted by: **Adaeze Ufomadu**

**WordMe** is an android app that recreates a simple version of the popular word game [Wordle](https://www.nytimes.com/games/wordle/index.html). 

Time spent: **25** hours spent in total

## Required Features

The following **required** functionality is completed:

- [x] **User has 3 chances to guess a random 4 letter word**
- [x] **After 3 guesses, user should no longer be able to submit another guess**
- [x] **After each guess, user sees the "correctness" of the guess**
- [x] **After all guesses are taken, user can see the target word displayed**

The following **optional** features are implemented:

- [ ] User can toggle between different word lists
- [x] User can see the 'correctness' of their guess through colors on the word 
- [x] User sees a visual change after guessing the correct word
- [x] User can tap a 'Reset' button to get a new word and clear previous guesses
- [x] User will get an error message if they input an invalid guess
- [x] User can see a 'streak' record of how many words they've guessed correctly.

The following **additional** features are implemented:

* [x] **Best streak is saved between sessions.** The highest streak the player has ever reached is stored with `SharedPreferences`, so it persists after the app is closed and reopened. It's displayed next to the current streak at the top of the screen.
* [x] **Visual counter for remaining guesses.** Filled and empty dots (●●● → ●●○ → ●○○) show how many chances are left at a glance, and turn red when the last guess is used.
* [x] The input field is capped at 4 characters and auto-capitalizes, so guesses always match the format of the target word.
* [x] The keyboard hides and the input field clears automatically after each submitted guess.

## Video Walkthrough

Here's a walkthrough of implemented user stories:

<img src='walkthrough.gif' title='Video Walkthrough' width='300' alt='Video Walkthrough' />

GIF created with [ScreenToGif](https://www.screentogif.com/)

## Image

Here's a screenshot of the game when you've succesfully guessed the word:

<img src='Project 1-WordMe SS.gif' title='Winning Game Image' width='300' alt='Win Image' />

## Notes

A few things that took some working through:

* **Coloring individual letters.** A `TextView` only has one `setTextColor()`, so tinting letters separately meant building a `SpannableString` and attaching a `ForegroundColorSpan` to each character index. Green marks a letter in the right place, amber a letter that's in the word but misplaced, and red a letter that isn't in the word at all. Collapsing the last two into a single color would have thrown away the most useful hint in the game.
* **Laying everything out in ConstraintLayout.** Getting the guess labels on the left and their values lined up on the right meant using a vertical `Guideline` at 55% plus `layout_constraintBaseline_toBaselineOf` so each value sits on the same baseline as its label, rather than trying to nudge margins until things looked right.
* **The provided `getRandomFourLetterWord()` had an off-by-one bug.** It used `(0..allWords.size)`, which is inclusive of `size` and can return an index one past the end of the list, crashing the app. Switching to `allWords.indices` fixed it.
* **Case sensitivity.** `getRandomFourLetterWord()` returns an uppercase word, so the user's input had to be `.uppercase()`d before comparing, otherwise a correct lowercase guess would never match.
* **Keeping track of round state.** A single `roundOver` flag drives whether the button submits a guess or starts a new round, which was cleaner than adding a second button and toggling visibility.
* **Streak vs. best streak.** The current streak resets to 0 on a loss, but the best streak only ever moves up, and only gets written to `SharedPreferences` when a new record is set.

## License

    Copyright 2026 Adaeze Ufomadu

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

        http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
