# QuoteQuest

A famous-quote quiz. `client/` is a Kotlin Multiplatform and Compose app for Android and desktop. `server/` is a Spring Boot REST API in Kotlin. The README covers the API, architecture and design decisions.

## Code style

- **Never break a statement across lines.** Every call, parameter list, modifier chain, collection and string stays on one line, however long it gets. There is no line width limit. A call opens up, with one argument per line, only when an argument is a lambda with a multi-line body.
- Trailing commas only on the lists that open up.
- **Do not run ktlint or the IDE's Reformat Code.** Either can split the long lines again. Indent with 4 spaces by hand.
