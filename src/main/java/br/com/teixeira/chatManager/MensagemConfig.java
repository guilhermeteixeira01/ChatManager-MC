package br.com.teixeira.chatManager;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.*;

public class MensagemConfig {
    private final File arquivo;
    private JsonObject mensagens;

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

            FileReader reader = new FileReader(arquivo);
            mensagens = new Gson().fromJson(reader, JsonObject.class);
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void salvarArquivoPadrao() throws IOException {
        JsonObject padrao = new JsonObject();
        padrao.addProperty("join", "§a➤ %player% §fentrou no servidor!");
        padrao.addProperty("quit", "§c➤ %player% §fdesconectou do servidor!");
        padrao.addProperty("bem_vindo", "§aBem-vindo ao §6Mine Brothers!");
        padrao.addProperty("convite_discord", "§fParticipe do nosso Discord: §bhttps://discord.gg/mxGBvZQEZf");

        FileWriter writer = new FileWriter(arquivo);
        new Gson().toJson(padrao, writer);
        writer.flush();
        writer.close();
    }

    public String getMensagem(String chave, String playerName) {
        if (mensagens.has(chave)) {
            return mensagens.get(chave).getAsString().replace("%player%", playerName);
        }
        return "";
    }
}
