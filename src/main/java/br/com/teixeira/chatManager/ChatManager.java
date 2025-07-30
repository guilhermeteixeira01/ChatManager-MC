package br.com.teixeira.chatManager;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.configuration.file.FileConfiguration;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.cacheddata.CachedMetaData;
import net.luckperms.api.event.EventBus;
import net.luckperms.api.event.user.UserDataRecalculateEvent;
import net.luckperms.api.event.group.GroupDataRecalculateEvent;

public final class ChatManager extends JavaPlugin implements Listener {

    private LuckPerms luckPerms;
    private MensagemConfig mensagemConfig;

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        mensagemConfig = new MensagemConfig(getDataFolder());

        getLogger().info("Plugin carregado com sucesso!");

        try {
            luckPerms = LuckPermsProvider.get();
            getLogger().info("LuckPerms detectado com sucesso!");

            EventBus eventBus = luckPerms.getEventBus();
            eventBus.subscribe(this, UserDataRecalculateEvent.class, this::onUserDataRecalculate);
            eventBus.subscribe(this, GroupDataRecalculateEvent.class, this::onGroupDataRecalculate);

        } catch (IllegalStateException e) {
            getLogger().warning("LuckPerms não encontrado! Usando prefixos do config.yml.");
        }
    }

    @EventHandler
    public void aoEntrar(PlayerJoinEvent evento) {
        Player jogador = evento.getPlayer();

        String joinMsg = mensagemConfig.getMensagem("join", jogador.getName());
        String bemVindo = mensagemConfig.getMensagem("bem_vindo", jogador.getName());
        String convite = mensagemConfig.getMensagem("convite_discord", jogador.getName());

        evento.setJoinMessage(joinMsg);
        jogador.sendMessage(bemVindo);
        jogador.sendMessage(convite);

        reloadConfig();
        aplicarPrefixoNaTab(jogador);
    }

    @EventHandler
    public void aoSair(PlayerQuitEvent evento) {
        Player jogador = evento.getPlayer();
        String msg = mensagemConfig.getMensagem("quit", jogador.getName());
        evento.setQuitMessage(msg);
    }

    public void aplicarPrefixoNaTab(Player player) {
        String prefixRaw = getPrefix(player);
        String prefix = ChatColor.translateAlternateColorCodes('&', prefixRaw);

        Scoreboard scoreboard = getServer().getScoreboardManager().getMainScoreboard();

        String teamName = "chat_" + player.getName();
        if (teamName.length() > 16) {
            teamName = teamName.substring(0, 16);
        }

        Team team = scoreboard.getTeam(teamName);
        if (team != null) {
            team.unregister();
        }

        team = scoreboard.registerNewTeam(teamName);
        team.setPrefix(prefix + " ");
        team.setSuffix("");

        team.addEntry(player.getName());

        player.setPlayerListName(prefix + ChatColor.WHITE + player.getName());
        player.setScoreboard(scoreboard);
    }

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();

        String prefix = ChatColor.translateAlternateColorCodes('&', getPrefix(player));
        String corDaMensagem = getChatColor(player);

        String format = prefix + ChatColor.WHITE + " %s: " + corDaMensagem + "%s";
        event.setFormat(format);
    }

    private String getPrefix(Player player) {
        if (luckPerms != null) {
            User user = luckPerms.getUserManager().getUser(player.getUniqueId());
            if (user != null) {
                CachedMetaData metaData = user.getCachedData().getMetaData();
                String prefix = metaData.getPrefix();
                if (prefix != null && !prefix.isEmpty()) {
                    return prefix;
                }
            }
        }
        FileConfiguration config = getConfig();
        return config.getString("prefixos." + player.getName(), "&7[Jogador]");
    }

    private String getChatColor(Player player) {
        if (luckPerms != null) {
            User user = luckPerms.getUserManager().getUser(player.getUniqueId());
            if (user != null) {
                CachedMetaData metaData = user.getCachedData().getMetaData();
                String colorMeta = metaData.getMetaValue("chatcolor");
                if (colorMeta != null && !colorMeta.isEmpty()) {
                    return ChatColor.translateAlternateColorCodes('&', colorMeta);
                }
            }
        }
        return ChatColor.WHITE.toString();
    }

    private void onUserDataRecalculate(UserDataRecalculateEvent event) {
        Player player = getServer().getPlayer(event.getUser().getUniqueId());
        if (player != null && player.isOnline()) {
            aplicarPrefixoNaTab(player);
            getLogger().info("Prefixo/metadados atualizados para " + player.getName());
        }
    }

    private void onGroupDataRecalculate(GroupDataRecalculateEvent event) {
        Group group = event.getGroup();
        String groupName = group.getName();

        for (Player player : getServer().getOnlinePlayers()) {
            User user = luckPerms.getUserManager().getUser(player.getUniqueId());
            if (user != null && user.getPrimaryGroup().equalsIgnoreCase(groupName)) {
                aplicarPrefixoNaTab(player);
                getLogger().info("Prefixo atualizado para " + player.getName() + " (grupo: " + groupName + ").");
            }
        }
    }
}
