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


## PlaceholderAPI + TAB integration

This build registers these PlaceholderAPI placeholders:
- `%recxmc_rank%` — `#1` or `UNRANKED`
- `%recxmc_rank_number%` — numeric rank, blank if unranked
- `%recxmc_prefix%` — configured colored rank prefix, e.g. `[#1]`

In TAB's `plugins/TAB/groups.yml`, add the placeholders to the group(s) used by your players:

```yaml
_DEFAULT_:
  tabprefix: "%recxmc_prefix% "
  tagprefix: "%recxmc_prefix% "
```

If your groups.yml already has `_DEFAULT_` or group entries, add only the `tabprefix` and `tagprefix` lines under the relevant existing group; do not duplicate the group key. Then run `/tab reload`.

The plugin no longer forces Bukkit scoreboard teams or player-list names, allowing TAB to control the TAB list and overhead nametags. PlaceholderAPI is a compile-only dependency and is not bundled; your server must have PlaceholderAPI installed.
