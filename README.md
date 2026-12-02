# Softball League Manager
An app for team managers to simplify tracking softball games and viewing team standings.

For future games, it will keep track of which teams will play and on which date.

For past games, it will keep track of which teams played, the date they played, who won and whether it was by forfeit or mercy rule, total scores, and innings with each team's number of runs scored.

Team managers will be able to see each team's overall standing based on the records of each game provided. They will also be able to see which games are upcoming and which ones have been played.
## Development Team
**BA / Business Client:** Richard Baird<br>
**Developer:** Bridget Loo<br>
**Project Manager / QA:** Shabnam Rohani
## Colours
**Cloud Blue**: #EDF4FA<br>
**Powder Sky**: #CFE3F1<br>
**Calm Ocean**: #8FB6D8<br>
**Dusty Denim**: #5F86A6<br>
**Midnight Blue**: #243A5E
## Fields
| Name              | Data Type | Description                                        |
| ----------------- | --------- | -------------------------------------------------- |
| id            | int       | Unique id for the game.                  |
| homeTeam          | string    | Name of the Home team.                             |
| roadTeam          | string    | Name of the Road team.                             |
| date          | string    | The date on which the game is scheduled to be played.                             |
| wasForfeited         | boolean   | Whether the game was forfeited or not.             |
| teamAtFault         | string    | Name of the team who forfeited the game, if applicable.                             |
| innings            | json       | A record of all the innings in the game.                  |
## Calculations
**Winning Team**<br> 
Calculate for a specific game.<br>
If forfeited, the winning team is the one that isn't at fault, <br>
else the team with the greater number of runs across all innings.

**Plus/Minus**<br> 
Calculated for a specific team.<br>
If the game was forfeited, the score differential is 7.<br>
If the game was not forfeited, the score differential is the absolute difference between the final scores of both teams.<br>
If the team was the winner, a '+' is added to the front of the score differential. If the team was the loser, a '-' is added to the front of the score differential.

**Runs in a Game**<br>
Calculated for a specific team in a specific game.<br>
Sum the total number of runs for the given team in the game.

## Report
**Standings**<br>
On the home page, teams are displayed in order of their standings within the league (sorted in descending order). Displays the number of games played, current standing, number of wins and losses, games behind rating, records for wins and losses at home and on the road, and the record of wins and losses for the last 5 games played.

Upcoming and past games are also displayed with basic information about them. All games provide the option to update or delete them.

**Team History Report**<br>
Select a team and get a list of all the games that that team played in (excludes scheduled games that have not happened yet).

A chart displays the team's score compared to their opponent's score for each game.

Each game is displayed in a card with the outcome, the opponent, the number of innings, the plus/minus value (score differential), and the final scores for the game.
