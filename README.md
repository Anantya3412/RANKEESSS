# RECXMC Rank Roulette

Paper 1.21.11 / Java 21 plugin source. Build with GitHub Actions using `.github/workflows/build.yml`.

## Commands
- `/rankedsmp reroll` — reroll every online player.
- `/rankedsmp reroll all` — same as above.
- `/rankedsmp reroll <player>` — reroll one online player.
- `/rankedsmp rank [player]` — view a rank.
- `/rankedsmp setrank <player> <number>` — assign a unique rank (online or previously-seen offline player).
- `/rankedsmp removerank <player>` — remove a rank (online or previously-seen offline player).
- `/rankedsmp reload` — reload configuration.

Admin permission: `recxmc.rankedsmp.admin` (default OP).

## Rank perks
Edit `rank-perks.hearts-by-rank` in `config.yml`. Values are maximum hearts, so 20 means 40 health points. Rank #1 defaults to 20 hearts. Health is applied when players join and when an online player's rank changes.

## TAB ordering
Scoreboard team names sort staff first, then ranked players in numeric order (#1, #2, #3...), then unranked players. Grant staff permission nodes:
- `recxmc.staff.owner`
- `recxmc.staff.admin`
- `recxmc.staff.mod`

Lower `tab.staff-priority` numbers appear first. The yellow, non-bold rank prefix is applied to the TAB list and overhead nametag using Bukkit scoreboard teams.

Compatibility note: other scoreboard/TAB plugins can override teams or sorting. Configure them not to override this plugin's teams, or use their native sorting integration.
