package net.recxmc.rankroulette;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RecxmcExpansion extends PlaceholderExpansion {
    private final RankRoulettePlugin plugin;

    public RecxmcExpansion(RankRoulettePlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "recxmc";
    }

    @Override
    public @NotNull String getAuthor() {
        return "RECXMC";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) return "";
        Integer rank = plugin.getRank(player.getUniqueId());

        return switch (params.toLowerCase()) {
            case "rank" -> rank == null ? "UNRANKED" : "#" + rank;
            case "rank_number" -> rank == null ? "" : String.valueOf(rank);
            case "prefix" -> plugin.getRankPrefix(player.getUniqueId());
            default -> null;
        };
    }
}
