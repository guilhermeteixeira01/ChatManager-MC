# ChatManager

Plugin para Minecraft que personaliza mensagens de entrada, saída e chat, integrando com LuckPerms para prefixos e cores personalizadas.

---

## Funcionalidades

- Mensagens customizadas para eventos de jogador entrar e sair, configuradas via arquivo `mensagens.json`.  
- Mensagens privadas de boas-vindas e convite para Discord.  
- Integração completa com LuckPerms para exibir prefixos e cores personalizados no chat e na lista TAB.  
- Atualização automática dos prefixos e cores quando dados do LuckPerms forem recarregados.

---

## Instalação

1. Coloque o arquivo `.jar` do plugin dentro da pasta `plugins` do servidor.  
2. Inicie o servidor para que o plugin crie a pasta e o arquivo `mensagens.json`.  
3. Edite o arquivo `mensagens.json` dentro da pasta `plugins/ChatManager` para personalizar as mensagens.  
4. Instale o LuckPerms para que os prefixos e cores funcionem corretamente.  
5. Reinicie o servidor após alterações no arquivo de mensagens.

---

## Configuração de mensagens

O arquivo `mensagens.json` é usado para definir as mensagens enviadas aos jogadores nos eventos:

- `"join"`: Mensagem de entrada que aparece para todos quando um jogador entra.  
- `"bem_vindo"`: Mensagem privada enviada ao jogador que entrou.  
- `"convite_discord"`: Mensagem privada enviada ao jogador com convite para o Discord.  
- `"quit"`: Mensagem que aparece para todos quando um jogador sai.

Exemplo simples de `mensagens.json`:

```json
{
  "join": "&a{player} entrou no servidor!",
  "bem_vindo": "&eBem-vindo ao servidor, {player}!",
  "convite_discord": "&9Entre no nosso Discord: discord.gg/exemplo",
  "quit": "&c{player} saiu do servidor."
}
