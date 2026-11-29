# Bank Number Filter

A RuneLite plugin that hides quantity numbers displayed on bank items when the stack quantity is below 2.

## Functionality

The plugin automatically hides quantity numbers according to the following rules:

| Item quantity | Display |
|---|---|
| 0 | Hidden |
| 1 | Hidden |
| 2 | Visible |
| 3+ | Visible |

## Features

- Automatically updates when opening the bank.
- Updates when switching bank tabs.
- Updates when searching or changing bank contents.
- Restores quantity numbers when the plugin is disabled.

## Running it

1. Open the project in IntelliJ IDEA.
2. Make sure you have Java 11 or newer installed.
3. Run `./gradlew run` (Windows: `gradlew.bat run`).

## Credits and License

Heavily based on the original Hide Bank Quantity plugin by Tyler Stephens.

Licensed under the BSD 2-Clause License. See `LICENSE` for details.
