# Intent: Find movies for my child more quickly
Author: Natthaphat Sikhodchakai and Nutdanai Saisakul, for the customer proxy (a parent of an 8-year-old). Status: draft.

## Problem
A parent has to open movies one by one to check each movie's rating.

## Proposed outcome
A parent can choose a rating to filter the movie list. They also want to see newer movies first.

## Affected users and systems
Parents first, then every moviegoer. The movie catalog of Rotten Potatoes (Movie, Rating and
MovieCatalog from L2). There is no web page yet: the behaviour is checked through the domain classes.

## Constraints
The app should not require a login, use age profiles, recommend movies, or collect personal information.
Plain Java this week, no database.

## Open questions
What should the user see if no movies match the selected rating?
Can the user select more than one rating at the same time?
