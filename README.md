# ChatManager

[![Java CI with Maven](https://github.com/guilhermeteixeira01/ChatManager-MC/actions/workflows/maven.yml/badge.svg)](https://github.com/guilhermeteixeira01/ChatManager-MC/actions/workflows/maven.yml)
![Java 17](https://img.shields.io/badge/Java-17-orange)
![Spigot/Paper](https://img.shields.io/badge/Spigot%2FPaper-1.20%2B-yellow)
[![License](https://img.shields.io/github/license/guilhermeteixeira01/ChatManager-MC)](LICENSE)

Plugin para servidores Minecraft (Spigot/Paper) que personaliza as mensagens de entrada, saída e o formato do chat, com integração ao **LuckPerms** para prefixos e cores.

---

## Funcionalidades

- Mensagens de entrada e saída customizáveis via `mensagens.json`.
- Mensagem privada de boas-vindas e convite para o Discord ao entrar.
- Prefixo do LuckPerms exibido no chat e na lista TAB.
- Cor da mensagem no chat definida por meta do LuckPerms (`chatcolor`).
- Atualização automática de prefixos quando os dados de um jogador ou grupo são recalculados no LuckPerms (sem precisar relogar).
- Suporte a códigos de cor com `&` (ou `§`).

---

## Requisitos

| Item      | Versão                     |
|-----------|----------------------------|
| Servidor  | Spigot / Paper 1.20+       |
| Java      | 17 ou superior             |
| LuckPerms | 5.4+ (opcional, recomendado) |

Sem o LuckPerms o plugin continua funcionando, mas todos os jogadores usam o prefixo padrão `&7[Jogador]`.

---

## Instalação

1. Baixe o `.jar` (ou compile, veja abaixo) e coloque na pasta `plugins/` do servidor.
2. Inicie o servidor — o plugin cria `plugins/ChatManager/mensagens.json`.
3. Edite o `mensagens.json` como quiser.
4. Reinicie o servidor para aplicar as alterações.

---

## Configuração de mensagens

Arquivo: `plugins/ChatManager/mensagens.json`

| Chave             | Quando aparece                                   | Quem vê       |
|-------------------|--------------------------------------------------|---------------|
| `join`            | Jogador entra no servidor                        | Todos         |
| `quit`            | Jogador sai do servidor                          | Todos         |
| `bem_vindo`       | Jogador entra no servidor                        | Só o jogador  |
| `convite_discord` | Jogador entra no servidor                        | Só o jogador  |

Use `%player%` para inserir o nome do jogador e `&` para cores.

Arquivo gerado por padrão:

```json
{
  "join": "&a➤ %player% &fentrou no servidor!",
  "quit": "&c➤ %player% &fdesconectou do servidor!",
  "bem_vindo": "&aBem-vindo ao &6Mine Brothers!",
  "convite_discord": "&fParticipe do nosso Discord: &bhttps://discord.gg/mxGBvZQEZf"
}
```

> O arquivo deve ser salvo em **UTF-8** para que símbolos como `➤` apareçam corretamente.

---

## Integração com LuckPerms

**Prefixo** (chat e TAB):

```
/lp group vip meta setprefix 100 "&6[VIP]"
```

**Cor da mensagem no chat** (meta `chatcolor`):

```
/lp group vip meta set chatcolor "&e"
```

Formato final do chat:

```
<prefixo> <jogador>: <mensagem na cor do chatcolor>
```

---

## Compilando

O projeto usa Maven:

```bash
mvn package
```

O `.jar` é gerado em `target/`. A cada push na `main`, o GitHub Actions também compila o plugin e disponibiliza o `.jar` como artefato da execução.

---

## Licença

Distribuído sob a licença descrita em [LICENSE](LICENSE).

Desenvolvido por **Guilherme Teixeira**.
