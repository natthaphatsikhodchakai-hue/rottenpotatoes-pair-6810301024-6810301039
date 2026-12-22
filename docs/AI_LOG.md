# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-22 | natthaphatsikhodchakai-hue and GunCodarith | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected the body and null test; kept 1 happy-path test and the @see cross-reference |
| 2026-12-22 | natthaphatsikhodchakai-hue and GunCodarith | Claude Code (Claude Sonnet 5.5) | MoviesController handlers index, newForm and create | 3 slice tests green on the draft; running app: GET /movies/1 was 404 and the rating list showed only -- choose --; our 2 tests for these were red on the draft and green after our fix | kept index, newForm and create; added show and ratings |
