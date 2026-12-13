# Desenvolvimento

[Voltar ao projeto](../README.md)

## Compilar com JDK 25

Na raiz do projeto, confira a JVM com o wrapper do Gradle e compile. A primeira execução precisa de internet para obter as dependências.

| Ambiente | Verificar JDK | Compilar | Abrir cliente de desenvolvimento |
| --- | --- | --- | --- |
| PowerShell | `.\gradlew.bat --version` | `.\gradlew.bat build` | `.\gradlew.bat runClient` |
| Linux ou macOS | `./gradlew --version` | `./gradlew build` | `./gradlew runClient` |

Se a JVM estiver incorreta, ajuste JAVA_HOME para o diretório do JDK 25. O JAR fica em `build/libs` após a compilação local.

## Onde alterar

- [LootToXp.java](../src/main/java/br/loottoxp/LootToXp.java) trata LivingDropsEvent no servidor com prioridade LOWEST. Soma as unidades, gera orbes e limpa a coleção de drops. Alterações posteriores de outros mods podem afetar o resultado.
- [loot_to_xp.json](../src/main/resources/data/loottoxp/enchantment/loot_to_xp.json) define níveis, peso, custos e itens aceitos.
- [in_enchanting_table.json](../src/main/resources/data/minecraft/tags/enchantment/in_enchanting_table.json) adiciona o encantamento à mesa sem substituir os demais.
- [gradle.properties](../gradle.properties) concentra versões e identificadores.

## Roteiro de validação manual

Use um mundo descartável com comandos. Repita em servidor dedicado. Registre a versão do NeoForge e os mods ativos ao relatar falhas.

| Cenário | Resultado esperado |
| --- | --- |
| Golpe final com espada comum | Drops normais |
| Golpe final com níveis I, II e III | Cada unidade gera respectivamente 25, 50 e 75 XP adicionais |
| Mob sem drops | Sem XP adicional |
| Morte por flecha, fogo ou queda | Sem conversão |
| Jogador morto em PvP | Inventário segue as regras do mundo |
| Pilhagem e Remendo | Conversão após Pilhagem e orbes disponíveis para reparo |
| Mesa de encantamentos | Loot to XP pode aparecer para espadas |

A compilação não executa testes de jogabilidade.
