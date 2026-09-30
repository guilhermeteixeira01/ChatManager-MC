package br.com.teixeira.chatManager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import org.bukkit.ChatColor;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class MensagemConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private final File arquivo;
    private JsonObject mensagens = new JsonObject();

    public MensagemConfig(File pastaDoPlugin) {
        this.arquivo = new File(pastaDoPlugin, "mensagens.json");

        if (!pastaDoPlugin.exists()) {
            pastaDoPlugin.mkdirs();
        }

        carregarOuCriarArquivo();
    }

    private void carregarOuCriarArquivo() {
        try {
            if (!arquivo.exists()) {
                salvarArquivoPadrao();
            }

            try (Reader reader = new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8)) {
                JsonObject lido = GSON.fromJson(reader, JsonObject.class);
                if (lido != null) {
                    mensagens = lido;
                }
            }
        } catch (IOException | JsonParseException e) {
            e.printStackTrace();
        }
    }

    private void salvarArquivoPadrao() throws IOException {
        JsonObject padrao = new JsonObject();
        padrao.addProperty("join", "&a➤ %player% &fentrou no servidor!");
        padrao.addProperty("quit", "&c➤ %player% &fdesconectou do servidor!");
        padrao.addProperty("bem_vindo", "&aBem-vindo ao &6Mine Brothers!");
        padrao.addProperty("convite_discord", "&fParticipe do nosso Discord: &bhttps://discord.gg/mxGBvZQEZf");

        try (Writer writer = new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8)) {
            GSON.toJson(padrao, writer);
        }
    }

    public String getMensagem(String chave, String playerName) {
        if (mensagens.has(chave)) {
            String mensagem = mensagens.get(chave).getAsString().replace("%player%", playerName);
            return ChatColor.translateAlternateColorCodes('&', mensagem);
        }
        return "";
    }
}
