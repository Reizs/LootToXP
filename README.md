![Loot to XP — NeoForge 26.3](docs/banner.svg)

<div align="center">

**Transforme os drops dos mobs em experiência com um golpe de espada.**

[Baixar v1.1.0](https://github.com/Reizs/LootToXP/releases/download/v1.1.0/loottoxp-1.1.0.jar) · [Instalação](#instalação) · [Guia de desenvolvimento](docs/DESENVOLVIMENTO.md) · [Relatar problema](https://github.com/Reizs/LootToXP/issues/new)

</div>

## Como funciona

Encante uma espada com **Loot to XP** na mesa de encantamentos. Quando você der o golpe final com ela, os itens que o mob soltaria viram orbes de XP no local da morte. A experiência normal do mob continua valendo.

| Nível | XP por unidade | Exemplo com 4 ossos e 2 flechas |
| :--- | ---: | ---: |
| I | 25 | 150 XP |
| II | 50 | 300 XP |
| III | 75 | 450 XP |

Cada unidade conta, mesmo dentro de uma pilha. **Pilhagem** pode aumentar a quantidade de itens convertidos. **Remendo** pode usar os orbes para reparar equipamentos.

> [!WARNING]
> A conversão inclui equipamentos e itens raros. Para guardar o loot de um chefe, dê o golpe final com outra espada.

Mortes de jogadores, disparos de arco e mortes por queda não ativam o encantamento.

## Instalação

1. Use Minecraft Java **26.3** com NeoForge **26.3.0.97**, a versão usada na compilação.
2. Baixe o arquivo [loottoxp-1.1.0.jar](https://github.com/Reizs/LootToXP/releases/download/v1.1.0/loottoxp-1.1.0.jar) e coloque-o na pasta <code>mods</code> da instância.
3. Reinicie o jogo. Em multiplayer, instale a mesma versão no servidor e nos clientes.

Não requer outros mods. Ao atualizar, retire o JAR antigo da pasta de mods. As espadas já encantadas usam os novos valores automaticamente.

### Teste rápido

Em um mundo com comandos habilitados, segure uma espada nova na mão principal e execute:

~~~mcfunction
/enchant @s loottoxp:loot_to_xp 3
~~~

Derrote um mob que solte itens. Confira se aparecem orbes de experiência e compare com uma espada comum. Para testar outros níveis, troque o último número por 1 ou 2.

## Licença

Todos os direitos reservados para o código original do mod. Os arquivos do modelo NeoForge MDK seguem a [licença MIT do modelo](TEMPLATE_LICENSE.txt).
